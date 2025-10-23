package com.sky.service;

import com.sky.dto.*;
import com.sky.entity.Orders;
import com.sky.result.PageResult;
import com.sky.vo.OrderPaymentVO;
import com.sky.vo.OrderStatisticsVO;
import com.sky.vo.OrderSubmitVO;

public interface OrderService {
    /**
     * 提交订单
     * @param ordersSubmitDTO
     */
    OrderSubmitVO orderSubmit(OrdersSubmitDTO ordersSubmitDTO);

    /**
     * 查看订单详情
     * @param id
     * @return
     */
    Orders selectOrderDetail(String id);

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
    void completeOrder(String id);

    /**
     * 分页搜索订单
     * @param ordersPageQueryDTO
     * @return
     */
    PageResult<Orders> pageSelectOrder(OrdersPageQueryDTO ordersPageQueryDTO);

    /**
     * 各个状态的订单数量统计
     * @return
     */
    OrderStatisticsVO countOrdersOfVariousStatus();

    /**
     * 订单支付
     * @param ordersPaymentDTO
     * @return
     */
    OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO) throws Exception;

    /**
     * 查询历史订单
     * @param page,pageSize,status
     */
    PageResult<Orders> selectHistoryOrders(String page,String pageSize,String status);

    /**
     * 派送订单
     * @param id
     */
    void deliveryOrder(String id);

    /**
     * 成功支付
     * @param outTradeNo
     */
    void paySuccess(String outTradeNo);

    /**
     * 催单
     * @param id
     */
    void reminderOrder(String id);

    /**
     * 再来一单
     * @param id
     */
    void repetition(String id);
}
