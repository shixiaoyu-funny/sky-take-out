package com.sky.controller.admin;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/dish")
public class DishController {
    @Autowired
    private DishService dishService;

    /**
     * 新增菜品
     * @param dish
     * @return
     */
    @PostMapping
    public Result addDish(@RequestBody DishDTO dish){
        dishService.addDish(dish);
        return Result.success();
    }

    /**
     * 分页查询菜品
     * @param dishPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    public Result getDishes(DishPageQueryDTO dishPageQueryDTO){
        PageResult<Dish> dishes = dishService.getDishes(dishPageQueryDTO);
        return Result.success(dishes);
    }

    /**
     * 菜品售卖状态
     * @param id
     * @param status
     * @return
     */
    @PostMapping("/status/{status}")
    public Result updateStatus(@RequestParam String id,@PathVariable String status){
        Dish dish=new Dish();
        dish.setStatus(Integer.parseInt(status));
        dish.setId(Long.valueOf(id));
        dishService.updateStatus(dish);
        return Result.success();
    }

    /**
     * 批量删除菜品
     * @param ids
     * @return
     */
    @DeleteMapping
    public Result deleteDishes(@RequestParam String ids){
        //处理数组
        String[] categoryIds = ids.split(",");
        dishService.deleteDishes(categoryIds);
        return Result.success();
    }

    /**
     * 根据id查询菜品
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result selectDishById(@PathVariable String id){
        Dish dish = dishService.selectDishById(id);
        return Result.success(dish);
    }

    /**
     * 根据分类查询菜品
     * @param categoryId
     * @return
     */
    @GetMapping("/list")
    public Result selectDishByCategory(@RequestParam String categoryId){
        List<Dish> dishs = dishService.selectDishByCategory(categoryId);
        return Result.success(dishs);
    }

    /**
     * 修改菜品
     * @param dishDTO
     * @return
     */
    @PutMapping
    public Result updateDish(@RequestBody DishDTO dishDTO){
        dishService.updateDish(dishDTO);
        return Result.success();
    }
}
