package com.sky.task;

import com.sky.entity.Orders;
import com.sky.mapper.OrderMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Slf4j
public class OrderTask {
    @Autowired
    private OrderMapper orderMapper;

    /**
     * 处理超时订单
     */
    @Scheduled(cron="0 * * * * *")//每分钟更新一次
    public void processOverTimeOrder(){
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime ltTime = now.minusMinutes(15);
        log.info("正在处理{}之前的超时订单...",ltTime);
        List<Orders> orders = orderMapper.processOverTimeOrder(ltTime, Orders.PENDING_PAYMENT);
        for(Orders order:orders){
            order.setStatus(Orders.CANCELLED);
            order.setCancelReason("订单超时，自动取消");
            order.setCancelTime(LocalDateTime.now());
            orderMapper.update(order);
        }
    }
    /**
     * 处理一直处于派送中的订单
     */
    @Scheduled(cron = "0 0 1 * * ? ")//每天凌晨一点更新
    public void processOrderInDelivery(){
        orderMapper.processOrderInDelivery(Orders.COMPLETED);
    }
}
