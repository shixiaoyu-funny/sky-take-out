package com.sky.controller.admin;

import com.sky.dto.*;
import com.sky.entity.Orders;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.OrderService;
import com.sky.vo.OrderStatisticsVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/order")
@Slf4j
@Api(value="订单接口")
public class OrderController {
    @Autowired
    private OrderService orderService;

    /**
     * 接单
     * @param ordersConfirmDTO
     * @return
     */
    @PutMapping("/confirm")
    @ApiOperation("接单")
    public Result acceptOrder(@RequestBody OrdersConfirmDTO ordersConfirmDTO){
        orderService.acceptOrder(ordersConfirmDTO);
        return Result.success();
    }

    /**
     * 拒单
     * @param rejectionDTO
     * @return
     */
    @ApiOperation("拒单")
    @PutMapping("/rejection")
    public Result rejectOrder(@RequestBody OrdersRejectionDTO rejectionDTO){
        orderService.rejectOrder(rejectionDTO);
        return Result.success();
    }

    /**
     * 完成订单
     * @param id
     * @return
     */
    @ApiOperation("完成订单")
    @PutMapping("/complete/{id}")
    public Result completeOrder(@PathVariable String id){
        orderService.completeOrder(id);
        return Result.success();
    }

    /**
     * 取消订单
     * @param cancelDTO
     * @return
     */
    @ApiOperation("取消订单")
    @PutMapping("/cancel")
    public Result cancelOrder(@RequestBody OrdersCancelDTO cancelDTO){
        orderService.cancelOrder(cancelDTO);
        return Result.success();
    }

    /**
     * 查询订单详情
     * @param id
     * @return
     */
    @ApiOperation("查询订单详情")
    @GetMapping("/details/{id}")
    public Result selectOrderDetail(@PathVariable String id){
        Orders orders = orderService.selectOrderDetail(id);
        return Result.success(orders);
    }

    /**
     * 分页搜索订单
     * @param ordersPageQueryDTO
     * @return
     */
    @ApiOperation("订单搜索")
    @GetMapping("/conditionSearch")
    public Result pageSelectOrder(OrdersPageQueryDTO ordersPageQueryDTO){
        PageResult<Orders> ordersPageResult = orderService.pageSelectOrder(ordersPageQueryDTO);
        return Result.success(ordersPageResult);
    }

    /**
     * 各个状态的订单数量统计
     * @return
     */
    @ApiOperation("各个状态的订单数量统计")
    @GetMapping("/statistics")
    public Result countOrdersOfVariousStatus(){
        OrderStatisticsVO statisticsVO = orderService.countOrdersOfVariousStatus();
        return Result.success(statisticsVO);
    }
    @ApiOperation("派送订单")
    @PutMapping("/delivery/{id}")
    public Result deliveryOrder(@PathVariable String id){
        orderService.deliveryOrder(id);
        return Result.success();
    }


}
