package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.service.WorkspaceService;
import com.sky.vo.BusinessDataVO;
import com.sky.vo.DishOverViewVO;
import com.sky.vo.OrderOverViewVO;
import com.sky.vo.SetmealOverViewVO;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/workspace")
public class WorkspaceController {
    @Autowired
    private WorkspaceService workspaceService;

    /**
     * 查询今日运营数据
     * @return
     */
    @ApiOperation("查询今日运营数据")
    @GetMapping("/businessData")
    public Result selectBusinessDate(){
        BusinessDataVO businessDataVO= workspaceService.selectBusinessDate();
        return Result.success(businessDataVO);
    }

    /**
     * 查询套餐总览
     * @return
     */
    @ApiOperation("查询套餐总览")
    @GetMapping("/overviewSetmeals")
    public Result selectSetmealOverview(){
        SetmealOverViewVO setmealOverViewVO=workspaceService.selectSetmealOverview();
        return Result.success(setmealOverViewVO);
    }

    /**
     * 查询菜品总览
     * @return
     */
    @ApiOperation("查询菜品总览")
    @GetMapping("/overviewDishes")
    public Result selectDishOverview(){
        DishOverViewVO dishOverViewVO= workspaceService.selectDishOverview();
        return Result.success(dishOverViewVO);
    }

    /**
     * 查询订单管理数据
     * @return
     */
    @ApiOperation("查询订单管理数据")
    @GetMapping("/overviewOrders")
    public Result overviewOrders(){
        OrderOverViewVO orderOverViewVO=workspaceService.selectOverviewOrders();
        return Result.success(orderOverViewVO);
    }

}
