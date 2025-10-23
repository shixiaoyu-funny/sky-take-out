package com.sky.controller.user;

import com.sky.entity.Setmeal;
import com.sky.result.Result;
import com.sky.service.SetmealService;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/setmeal")
@Api(tags="用户端套餐接口")
@Slf4j
public class SetmealUserController {
    @Autowired
    private SetmealService setmealService;

    /**
     * 根据分类id查询套餐
     * @param categoryId
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("根据分类id查询套餐")
    public Result selectSetmealByCategoryId(@RequestParam String categoryId){
        log.info("根据分类id查询套餐：{}",categoryId);
        Long id = Long.valueOf(categoryId);
        SetmealVO setmealVO = setmealService.selectSetmealByCategoryId(id);
        return Result.success(setmealVO);
    }

    /**
     * 根据套餐id查询包含的菜品
     * @param id
     * @return
     */

    @GetMapping("/dish/{id}")
    @ApiOperation("根据套餐id查询包含的菜品")
    public Result selectDishesBySetmealId(@PathVariable String id){
        log.info("根据套餐id查询包含的菜品：{}",id);
        List<DishItemVO> SetmealDishes=setmealService.selectDishesBySetmealId(Long.valueOf(id));
        return Result.success(SetmealDishes);
    }
}
