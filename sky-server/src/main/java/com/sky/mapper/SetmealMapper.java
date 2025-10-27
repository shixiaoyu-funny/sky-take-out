package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.entity.SetmealDish;
import com.sky.enumeration.OperationType;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SetmealMapper {
    /**
     * 根据分类id查询套餐
     * @param id
     * @return
     */
    SetmealVO selectSetmealByCategoryId(Long id);

    /**
     * 根据套餐id查询包含的菜品
     * @param id
     * @return
     */
    List<DishItemVO> selectDishesBySetmealId(Long id);

    /**
     * 添加套餐
     * @param setmealDTO
     */
    @AutoFill(value= OperationType.INSERT)
    void addSetmeal(SetmealDTO setmealDTO);

    /**
     * 添加菜品
     * @param setmealDish
     */
    void addDishes(SetmealDish setmealDish);

    /**
     * 分页查询
     * @param setmealPageQueryDTO
     * @return
     */
    List<Setmeal> pageSelect(SetmealPageQueryDTO setmealPageQueryDTO);

    /**
     * 修改套餐
     * @param setmealDTO
     */
    void updateSetmeal(SetmealDTO setmealDTO);

    /**
     * 修改菜品
     * @param setmealDish
     */
    void updateDish(SetmealDish setmealDish);

    /**
     * 修改套餐售卖状态
     * @param status
     * @param id
     */
    void updateSetmealStatus(int status, long id);

    /**
     * 删除套餐
     * @param id
     */
    void deleteSetmeal(int id);

    /**
     * 删除套餐菜品
     * @param id
     */
    void deleteDishes(int id);
}
