package com.sky.mapper;

import com.sky.dto.*;
import com.sky.entity.OrderDetail;
import com.sky.entity.Orders;
import com.sky.vo.OrderStatisticsVO;
import com.sky.vo.OrderSubmitVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface OrderMapper {
    /**
     * 插入订单信息
     * @param orders
     */
    void orderSubmit(Orders orders);

    /**
     * 插入订单详细信息
     * @param orderDetail
     */
    void submitOrderDetail(OrderDetail orderDetail);
    /**
     * 查看订单详情
     * @param id
     * @return
     */
    Orders selectOrderDetail(long id);

    /**
     * 根据订单号查询订单
     * @param orderNumber
     */
    @Select("select * from orders where number = #{orderNumber}")
    Orders getByNumber(String orderNumber);

    /**
     * 修改订单信息
     * @param orders
     */
    void update(Orders orders);

    /**
     * 取消订单
     * @param ordersCancelDTO
     */
    void cancelOrder(OrdersCancelDTO ordersCancelDTO);

    /**
     * 接单
     * @param ordersConfirmDTO
     */
    void acceptOrder(OrdersConfirmDTO ordersConfirmDTO);

    /**
     * 拒单
     * @param rejectionDTO
     */
    void rejectOrder(OrdersRejectionDTO rejectionDTO);

    /**
     * 完成订单
     * @param id
     */
    void completeOrder(Long id);

    /**
     * 分页搜索订单
     * @param ordersPageQueryDTO
     * @return
     */
    List<Orders> pageSelectOrder(OrdersPageQueryDTO ordersPageQueryDTO);

    /**
     * 各个状态的订单数量统计
     * @return
     */
    OrderStatisticsVO countOrdersOfVariousStatus();

    /**
     * 微信支付
     */
    void payment(Integer orderStatus, Integer orderPaidStatus, String orderNumber);

    /**
     * 查询历史订单
     * @param ordersPageQueryDTO
     * @return
     */
    List<Orders> selectHistoryOrders(OrdersPageQueryDTO ordersPageQueryDTO);

    /**
     * 分页查询时批量返回菜品详情数据
     * @param orderIds
     * @return
     */
    List<OrderDetail> selectOrderDetailById(List<Long> orderIds);

    /**
     * 推送订单
     * @param id
     */
    void deliveryOrder(long id);

    /**
     * 根据订单id查询订单
     *
     * @param id
     * @return
     */
    OrderSubmitVO selectOrderById(Long id);

    /**
     * 查询超时订单
     */
    @Select("select * from orders where order_time<#{ltTime} and status=#{status};")
    List<Orders> processOverTimeOrder(LocalDateTime ltTime, Integer status);

    /**
     * 处理派送中订单
     * @param status
     */
    void processOrderInDelivery(Integer status);

    /**
     * 根据id查询订单
     * @param id
     * @return
     */
    @Select("select * from orders where id=#{id}")
    Orders getByOrderId(String id);
}
