package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.entity.DishFlavor;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DishMapper {
    //新增菜品
    @AutoFill(value= OperationType.INSERT)
    void addDish(DishDTO dish);
    //新增菜品时的口味做法配置
    void addDishFlavor(DishFlavor df);

    List<Dish> getDishes(DishPageQueryDTO dishPageQueryDTO);

    void updateStatus(Dish dish);

    void deleteDishes(int id);

    Dish selectDishById(Long id);

    List<Dish> selectDishByCategory(Long id);
    @AutoFill(value= OperationType.UPDATE)
    void updateDish(DishDTO dishDTO);
}
