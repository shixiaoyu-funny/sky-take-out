package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;

import java.util.List;

public interface DishService {
    //新增菜品
    DishDTO addDish(DishDTO dish);

    PageResult<Dish> getDishes(DishPageQueryDTO dishPageQueryDTO);

    Dish updateStatus(Dish dish);

    void deleteDishes(String[] categoryIds);

    Dish selectDishById(String id);

    List<Dish> selectDishByCategory(String categoryId);

    DishDTO updateDish(DishDTO dishDTO);
}
