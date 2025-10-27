package com.sky.service;

import com.sky.vo.BusinessDataVO;
import com.sky.vo.DishOverViewVO;
import com.sky.vo.OrderOverViewVO;
import com.sky.vo.SetmealOverViewVO;

import java.time.LocalDateTime;

public interface WorkspaceService {
    /**
     * 查询今日运营数据
     * @return
     */
    BusinessDataVO selectBusinessDate();

    /**
     * 查询套餐总览
     * @return
     */
    SetmealOverViewVO selectSetmealOverview();

    /**
     * 查询菜品总览
     * @return
     */
    DishOverViewVO selectDishOverview();

    /**
     * 查看订单总览
     * @return
     */
    OrderOverViewVO selectOverviewOrders();

    /**
     * 查询30日内的数据
     * @param beginTime
     * @param endTime
     */
    BusinessDataVO selectBusinessDateOf30Days(LocalDateTime beginTime, LocalDateTime endTime);
}
