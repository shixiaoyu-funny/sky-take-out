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
    /**
     * 新增菜品
     * @param dish
     */
    @AutoFill(value= OperationType.INSERT)
    void addDish(DishDTO dish);

    /**
     * 新增菜品时的口味做法配置
     * @param df
     */
    void addDishFlavor(DishFlavor df);

    /**
     * 获取菜品
     * @param dishPageQueryDTO
     * @return
     */
    List<Dish> getDishes(DishPageQueryDTO dishPageQueryDTO);

    /**
     * 修改菜品
     * @param dish
     */
    void updateStatus(Dish dish);

    /**
     * 删除菜品
     * @param id
     */
    void deleteDishes(int id);

    /**
     * 根据id获取菜品
     * @param id
     * @return
     */
    Dish selectDishById(Long id);

    /**
     * 根据分类获取菜品
     * @param id
     * @return
     */
    List<Dish> selectDishByCategory(Long id);
    @AutoFill(value= OperationType.UPDATE)
    void updateDish(DishDTO dishDTO);
}
