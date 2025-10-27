package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;

import java.util.List;

public interface DishService {
    /**
     * 新增菜品
     * @param dish
     * @return
     */
    DishDTO addDish(DishDTO dish);

    /**
     * 分页查询菜品
     * @param dishPageQueryDTO
     * @return
     */
    PageResult<Dish> getDishes(DishPageQueryDTO dishPageQueryDTO);

    /**
     * 修改菜品状态
     * @param dish
     * @return
     */
    Dish updateStatus(Dish dish);

    /**
     * 删除菜品
     * @param categoryIds
     */
    void deleteDishes(String[] categoryIds);

    /**
     * 根据id查询菜品
     * @param id
     * @return
     */
    Dish selectDishById(String id);

    /**
     * 根据分类查询菜品
     * @param categoryId
     * @return
     */
    List<Dish> selectDishByCategory(String categoryId);

    /**
     * 修改菜品信息
     * @param dishDTO
     * @return
     */
    DishDTO updateDish(DishDTO dishDTO);
}
