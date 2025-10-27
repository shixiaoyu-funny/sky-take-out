package com.sky.mapper;

import com.sky.vo.BusinessDataVO;
import org.apache.ibatis.annotations.Mapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Mapper
public interface WorkspaceMapper {

    /**
     * 查询新增用户
     * @param startOfDay
     * @param endOfDay
     * @return
     */
    Map<String, Long> selectNewUsersCount(LocalDateTime startOfDay, LocalDateTime endOfDay);

    /**
     * 查询订单相关
     * @param startOfDay
     * @param endOfDay
     */
    Map<String, Object> selectOrderRelativity(LocalDateTime startOfDay, LocalDateTime endOfDay);
    /**
     * 查询套餐总览
     * @return
     */
    Map<String, BigDecimal> selectSetmealOverview();

    /**
     * 查询菜品总览
     * @return
     */
    Map<String,BigDecimal> selectDishOverview();

    /**
     * 查询订单总览
     * @return
     */
    Map<String, BigDecimal> selectOverviewOrders();
}
