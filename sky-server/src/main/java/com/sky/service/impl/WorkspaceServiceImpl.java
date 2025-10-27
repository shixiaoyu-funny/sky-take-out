package com.sky.service.impl;

import com.sky.mapper.WorkspaceMapper;
import com.sky.service.WorkspaceService;
import com.sky.vo.BusinessDataVO;
import com.sky.vo.DishOverViewVO;
import com.sky.vo.OrderOverViewVO;
import com.sky.vo.SetmealOverViewVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Map;

@Service
@Slf4j
public class WorkspaceServiceImpl implements WorkspaceService {
    @Autowired
    private WorkspaceMapper workspaceMapper;

    /**
     * 查询今日运营数据
     *
     * @return
     */
    @Override
    public BusinessDataVO selectBusinessDate() {
        //时间范围
        ZoneId zoneId = ZoneId.of("Asia/Shanghai");
        LocalDateTime startOfDay = LocalDate.now(zoneId).atStartOfDay();
        LocalDateTime endOfDay = LocalDate.now(zoneId).plusDays(1).atStartOfDay().minus(1, ChronoUnit.MILLIS);
        //获取相关数据
        Map<String, Long> resMapOfNewUser = workspaceMapper.selectNewUsersCount(startOfDay, endOfDay);
        Map<String, Object> resMapOfOrder = workspaceMapper.selectOrderRelativity(startOfDay, endOfDay);
        Integer newUsers = resMapOfNewUser.get("newUsers") == null ? 0 : resMapOfNewUser.get("newUsers").intValue();
        Integer validOrderCount = resMapOfOrder.get("validOrderCount")==null?0:((Long)resMapOfOrder.get("validOrderCount")).intValue();
        Double orderCompletionRate = resMapOfOrder.get("orderCompletionRate")==null?0.0:((BigDecimal)resMapOfOrder.get("orderCompletionRate")).doubleValue();
        Double unitPrice = resMapOfOrder.get("unitPrice")==null?0.0:((BigDecimal)resMapOfOrder.get("unitPrice")).doubleValue();
        Double turnover = resMapOfOrder.get("turnover")==null?0.0:((BigDecimal)resMapOfOrder.get("turnover")).doubleValue();
        log.info("营业额：{}，有效订单数：{}，订单完成率：{}，平均客单价：{}，新增用户数：{}", turnover, validOrderCount, orderCompletionRate, unitPrice, newUsers);
        return new BusinessDataVO(turnover, validOrderCount, orderCompletionRate, unitPrice, newUsers);
    }

    /**
     * 查询套餐总览
     *
     * @return
     */
    @Override
    public SetmealOverViewVO selectSetmealOverview() {
        Map<String, BigDecimal> resMap = workspaceMapper.selectSetmealOverview();
        Integer sold = resMap.get("sold") == null ? 0 : resMap.get("sold").intValue();
        Integer discontinued = resMap.get("discontinued") == null ? 0 : resMap.get("discontinued").intValue();
        return new SetmealOverViewVO(sold, discontinued);
    }

    /**
     * 查询菜品总览
     * @return
     */
    @Override
    public DishOverViewVO selectDishOverview() {
        Map<String,BigDecimal> resMap = workspaceMapper.selectDishOverview();
        Integer sold = resMap.get("sold") == null ? 0 : resMap.get("sold").intValue();
        Integer discontinued = resMap.get("discontinued") == null ? 0 : resMap.get("discontinued").intValue();
        return new DishOverViewVO(sold, discontinued);
    }

    /**
     * 查询订单总览
     * @return
     */
    @Override
    public OrderOverViewVO selectOverviewOrders() {
        Map<String,BigDecimal> resMap = workspaceMapper.selectOverviewOrders();
        Integer waitingOrders = resMap.get("waitingOrders") == null ? 0 : resMap.get("waitingOrders").intValue();
        Integer deliveredOrders = resMap.get("deliveredOrders") == null ? 0 : resMap.get("deliveredOrders").intValue();
        Integer completedOrders = resMap.get("completedOrders") == null ? 0 : resMap.get("completedOrders").intValue();
        Integer cancelledOrders = resMap.get("cancelledOrders") == null ? 0 : resMap.get("cancelledOrders").intValue();
        Integer allOrders = resMap.get("allOrders") == null ? 0 : resMap.get("allOrders").intValue();
        return new OrderOverViewVO(waitingOrders, deliveredOrders, completedOrders, cancelledOrders, allOrders);
    }

    /**
     * 查询近30日运营数据
     * @param beginTime
     * @param endTime
     * @return
     */
    @Override
    public BusinessDataVO selectBusinessDateOf30Days(LocalDateTime beginTime, LocalDateTime endTime) {
        //获取相关数据
        Map<String, Long> resMapOfNewUser = workspaceMapper.selectNewUsersCount(beginTime, endTime);
        Map<String, Object> resMapOfOrder = workspaceMapper.selectOrderRelativity(beginTime, endTime);
        Integer newUsers = resMapOfNewUser.get("newUsers") == null ? 0 : resMapOfNewUser.get("newUsers").intValue();
        Integer validOrderCount = resMapOfOrder.get("validOrderCount")==null?0:((Long)resMapOfOrder.get("validOrderCount")).intValue();
        Double orderCompletionRate = resMapOfOrder.get("orderCompletionRate")==null?0.0:((BigDecimal)resMapOfOrder.get("orderCompletionRate")).doubleValue();
        Double unitPrice = resMapOfOrder.get("unitPrice")==null?0.0:((BigDecimal)resMapOfOrder.get("unitPrice")).doubleValue();
        Double turnover = resMapOfOrder.get("turnover")==null?0.0:((BigDecimal)resMapOfOrder.get("turnover")).doubleValue();
        log.info("营业额：{}，有效订单数：{}，订单完成率：{}，平均客单价：{}，新增用户数：{}", turnover, validOrderCount, orderCompletionRate, unitPrice, newUsers);
        return new BusinessDataVO(turnover, validOrderCount, orderCompletionRate, unitPrice, newUsers);
    }
}
