package com.sky.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sky.constant.MessageConstant;
import com.sky.context.GetBasedInfo;
import com.sky.dto.*;
import com.sky.entity.*;
import com.sky.exception.AddressBookBusinessException;
import com.sky.exception.OrderBusinessException;
import com.sky.exception.ShoppingCartBusinessException;
import com.sky.mapper.AddressMapper;
import com.sky.mapper.OrderMapper;
import com.sky.mapper.ShoppingCartMapper;
import com.sky.mapper.UserMapper;
import com.sky.result.PageResult;
import com.sky.service.OrderService;
import com.sky.utils.WeChatPayUtil;
import com.sky.vo.OrderPaymentVO;
import com.sky.vo.OrderStatisticsVO;
import com.sky.vo.OrderSubmitVO;
import com.sky.websocket.WebSocketServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private ShoppingCartMapper shoppingCartMapper;
    @Autowired
    private AddressMapper addressMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private WeChatPayUtil weChatPayUtil;
    @Autowired
    private WebSocketServer webSocketServer;
    private Orders orders;

    /**
     * 提交订单
     * @param ordersSubmitDTO
     */
    @Transactional
    @Override
    public OrderSubmitVO orderSubmit(OrdersSubmitDTO ordersSubmitDTO) {
        Long userId = GetBasedInfo.getCurrentId();
        //查询用户地址信息，如果为空，则抛出异常
        AddressBook address = addressMapper.getAddressById(ordersSubmitDTO.getAddressBookId(), userId);
        if(address==null){
            throw new AddressBookBusinessException(MessageConstant.ADDRESS_BOOK_IS_NULL);
        }
        //查询用户的购物车，如果为空，则抛出异常
        List<ShoppingCart> shoppingCartList = shoppingCartMapper.selectShoppingCarts(userId);
        if(shoppingCartList==null || shoppingCartList.isEmpty()){
            throw new ShoppingCartBusinessException(MessageConstant.SHOPPING_CART_IS_NULL);
        }
        //对orders进行数据拷贝
        Orders orders=new Orders();
        BeanUtils.copyProperties(ordersSubmitDTO, orders);
//对orders里面剩余属性进行手动处理
        //订单相关属性
        orders.setStatus(Orders.PENDING_PAYMENT);
        orders.setPayStatus(Orders.UN_PAID);
        //系统生成 / 关联的核心属性
        //订单号处理（采用时间戳+用户id）
        String number= generateOrderNumber(userId);
        orders.setNumber(number);
        orders.setUserId(userId);
        //用户信息与地址详情属性
        orders.setPhone(address.getPhone());
        StringBuilder sb=new StringBuilder();
        sb.append(address.getProvinceName()).append(address.getCityName()).append(address.getDistrictName()).append(address.getDetail());
        orders.setAddress(sb.toString());
        orders.setConsignee(address.getConsignee());

        //插入订单信息
        orderMapper.orderSubmit(orders);
        //插入订单详细信息
        for(ShoppingCart shoppingCart:shoppingCartList){
            OrderDetail orderDetail=new OrderDetail();
            BeanUtils.copyProperties(shoppingCart,orderDetail);
            orderDetail.setOrderId(orders.getId());
            orderMapper.submitOrderDetail(orderDetail);
        }
        this.orders=orders;
        //查询相关订单信息并返回
        return orderMapper.selectOrderById(orders.getId());
    }

    private static String generateOrderNumber(Long userId) {
        return System.currentTimeMillis() + "00" + userId;
    }

    /**
     * 查看订单详情
     * @param id
     * @return
     */
    @Override
    public Orders selectOrderDetail(String id) {
        return orderMapper.selectOrderDetail(Long.parseLong(id));
    }

    /**
     * 取消订单
     * @param ordersCancelDTO
     */
    @Override
    public void cancelOrder(OrdersCancelDTO ordersCancelDTO) {
        Long id = ordersCancelDTO.getId();
        ordersCancelDTO.setId(id);
        if(id==0){
           throw new OrderBusinessException(MessageConstant.ORDER_NOT_FOUND);
        }
        orderMapper.cancelOrder(ordersCancelDTO);
    }

    /**
     * 接单
     * @param ordersConfirmDTO
     */
    @Override
    public void acceptOrder(OrdersConfirmDTO ordersConfirmDTO) {
        orderMapper.acceptOrder(ordersConfirmDTO);
    }

    /**
     * 拒单
     * @param rejectionDTO
     */
    @Override
    public void rejectOrder(OrdersRejectionDTO rejectionDTO) {
        orderMapper.rejectOrder(rejectionDTO);
    }

    /**
     * 完成订单
     * @param id
     */
    @Override
    public void completeOrder(String id) {
        orderMapper.completeOrder(Long.valueOf(id));
    }

    /**
     * 分页搜索订单
     * @param ordersPageQueryDTO
     * @return
     */
    @Override
    public PageResult<Orders> pageSelectOrder(OrdersPageQueryDTO ordersPageQueryDTO) {
        PageHelper.startPage(ordersPageQueryDTO.getPage(),ordersPageQueryDTO.getPageSize());
        List<Orders> orders = orderMapper.pageSelectOrder(ordersPageQueryDTO);
        //单独查询每个订单对应的菜品并单独封装
        //1.提取每个订单的订单id
        List<Long> orderIds = orders.stream().map(Orders::getId)//提取所有订单id作为一个集合，相当于改变类型为List<Long>
                .collect(Collectors.toList());
        //2.把id集合传给selectOrderDetailById,在写SQL代码的时候使用foreach进行批量查询并将查询结果存入数组
        List<OrderDetail> orderDetails = orderMapper.selectOrderDetailById(orderIds);
        //3.按订单id进行分组，将分组结果存入map集合中
        Map<Long, List<OrderDetail>> orderDetailMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetail::getOrderId));
        orders.forEach(order->{
            order.setOrderDetailList(orderDetailMap.getOrDefault(order.getId(), Collections.EMPTY_LIST));
        });
        setOrderDishes(orders);
        Page<Orders> p=(Page<Orders>) orders;

        return new PageResult<>(p.getTotal(),p.getResult());
    }

    /**
     * 为订单列表设置菜品名称字符串（将订单关联的菜品名称拼接后，设置到订单对应的字段中）
     * @param orders
     */
    private static void setOrderDishes(List<Orders> orders) {
        for(Orders order: orders){
            List<OrderDetail> dishes = order.getOrderDetailList();
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<dishes.size();i++){
                OrderDetail dish=dishes.get(i);
                if(i!=dishes.size()-1){
                    sb.append(dish.getName()).append(",");
                }
                else{
                    sb.append(dish.getName());
                }

            }
            String orderDishes = sb.toString();
            order.setOrderDishes(orderDishes);
        }
    }

    /**
     * 各个状态的订单数量统计
     * @return
     */
    @Override
    public OrderStatisticsVO countOrdersOfVariousStatus() {
        return orderMapper.countOrdersOfVariousStatus();
    }

    /**
     * 订单支付
     *
     * @param ordersPaymentDTO
     * @return
     */
    public OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO) throws Exception {
        // 当前登录用户id
        Long userId = GetBasedInfo.getCurrentId();
        User user = userMapper.getUserById(userId);

//        //调用微信支付接口，生成预支付交易单
//        JSONObject jsonObject = weChatPayUtil.pay(
//                ordersPaymentDTO.getOrderNumber(), //商户订单号
//                new BigDecimal(0.01), //支付金额，单位 元
//                "苍穹外卖订单", //商品描述
//                user.getOpenid() //微信用户的openid
//        );
//
//        if (jsonObject.getString("code") != null && jsonObject.getString("code").equals("ORDERPAID")) {
//            throw new OrderBusinessException("该订单已支付");
//        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("code","ORDERPAID");
        OrderPaymentVO vo = jsonObject.toJavaObject(OrderPaymentVO.class);
        vo.setPackageStr(jsonObject.getString("package"));
        Integer OrderPaidStatus = Orders.PAID;//支付状态，已支付
        Integer OrderStatus = Orders.TO_BE_CONFIRMED;  //订单状态，待接单
        String orderNumber= orders.getNumber();
        orderMapper.payment(OrderStatus, OrderPaidStatus,orderNumber);
        return vo;
    }

    /**
     * 支付成功，修改订单状态
     *
     * @param outTradeNo
     */
    public void paySuccess(String outTradeNo) {

        // 根据订单号查询订单
        Orders ordersDB = orderMapper.getByNumber(outTradeNo);

        // 根据订单id更新订单的状态、支付方式、支付状态、结账时间
        Orders orders = Orders.builder()
                .id(ordersDB.getId())
                .status(Orders.TO_BE_CONFIRMED)
                .payStatus(Orders.PAID)
                .checkoutTime(LocalDateTime.now())
                .build();
        orderMapper.update(orders);

        //利用WebSocket向客户端群发消息
        //约定type属性：1：来单提醒 2：客户催单
        Map map=new HashMap();
        map.put("type",1);
        map.put("orderId",ordersDB.getId());
        map.put("content","订单号："+outTradeNo);
        String message = JSONObject.toJSONString(map);
        webSocketServer.sendToAllClient(message);
    }

    /**
     * 催单
     * @param id
     */
    @Override
    public void reminderOrder(String id) {
        // 根据订单号查询订单
        Orders ordersDB = orderMapper.getByOrderId(id);
        //利用WebSocket向客户端催单
        Map map=new HashMap();
        map.put("type",2);
        map.put("orderId",id);
        map.put("content","订单号"+ordersDB.getNumber());
        String message = JSONObject.toJSONString(map);
        webSocketServer.sendToAllClient(message);
    }

    /**
     * 再来一单
     * @param orderId
     */
    @Override
    public void repetition(String orderId) {
        //获取用户id
        Long userId = GetBasedInfo.getCurrentId();
        //清空订单
        shoppingCartMapper.cleanShoppingCart(userId);
        long id = Long.parseLong(orderId);
        Orders order = orderMapper.selectOrderDetail(id);
        List<OrderDetail> orderDetailList = order.getOrderDetailList();
        for(OrderDetail orderDetail:orderDetailList){
            ShoppingCartDTO shoppingCartDTO=new ShoppingCartDTO();
            //赋值
            shoppingCartDTO.setDishId(orderDetail.getDishId());
            shoppingCartDTO.setDishFlavor(orderDetail.getDishFlavor());
            shoppingCartDTO.setSetmealId(orderDetail.getSetmealId());
            shoppingCartDTO.setUserId(orderDetail.getUserId());
            shoppingCartMapper.addShoppingCart(shoppingCartDTO);
        }
    }


    /**
     * 查询历史订单
     * @param page,pageSize,status
     */
    @Override
    public PageResult<Orders> selectHistoryOrders(String page,String pageSize,String statusStr) {
        //赋值：
        OrdersPageQueryDTO ordersPageQueryDTO=new OrdersPageQueryDTO();
        ordersPageQueryDTO.setPage(Integer.parseInt(page));
        ordersPageQueryDTO.setPageSize(Integer.parseInt(pageSize));
        Integer status=null;
        if(statusStr!=null){
            if(statusStr.isEmpty()){
                status=null;
            }
            else{
                status=Integer.parseInt(statusStr);
            }
        }
        ordersPageQueryDTO.setStatus(status);
        //获取当前用户id
        Long userId = GetBasedInfo.getCurrentId();
        ordersPageQueryDTO.setUserId(userId);
        PageHelper.startPage(ordersPageQueryDTO.getPage(),ordersPageQueryDTO.getPageSize());
        List<Orders> orders = orderMapper.selectHistoryOrders(ordersPageQueryDTO);
        //1.收集所有订单id
        List<Long> orderIds = orders.stream().map(Orders::getId).collect(Collectors.toList());
        log.info("订单id:{}",orderIds);
        //2.收集指定订单对应的详细信息
        List<OrderDetail> orderDetails = orderMapper.selectOrderDetailById(orderIds);
        //3.按订单id进行分组，将分组结果存入map集合中
        Map<Long, List<OrderDetail>> orderDetailMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetail::getOrderId));
        orders.forEach(order->{
            order.setOrderDetailList(orderDetailMap.getOrDefault(order.getId(),Collections.EMPTY_LIST));//根据id获取对应菜品信息，如果菜品不存在，默认存空列表
        });
        setOrderDishes(orders);
        Page<Orders> p=(Page<Orders>) orders;
        log.info("数据信息：{}",p.getResult());
        return new PageResult<>(p.getTotal(),p.getResult());

    }

    /**
     * 派送订单
     * @param id
     */
    @Override
    public void deliveryOrder(String id) {
        orderMapper.deliveryOrder(Long.parseLong(id));
    }
}
