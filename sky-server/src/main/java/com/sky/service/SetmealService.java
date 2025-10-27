package com.sky.service;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.result.PageResult;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;

import java.util.List;

public interface SetmealService {
    /**
     * 根据分类id查询套餐
     * @param id
     * @return
     */
    SetmealVO selectSetmealByCategoryId(Long id);

    /**
     * 根据套餐id查询套餐菜品
     * @param id
     * @return
     */
    List<DishItemVO> selectDishesBySetmealId(Long id);

    /**
     * 新增套餐
     * @param setmealDTO
     * @return
     */
    SetmealDTO addSetmeal(SetmealDTO setmealDTO);

    /**
     * 分页查询套餐
     * @param setmealPageQueryDTO
     * @return
     */
    PageResult<Setmeal> pageSelect(SetmealPageQueryDTO setmealPageQueryDTO);

    /**
     * 修改套餐
     * @param setmealDTO
     * @return
     */
    SetmealDTO updateSetmeal(SetmealDTO setmealDTO);

    /**
     * 修改套餐状态
     * @param status
     * @param id
     */
    void updateSetmealStatus(String status, String id);

    /**
     * 删除套餐
     * @param ids
     */
    void deleteSetmeals(String ids);
}
