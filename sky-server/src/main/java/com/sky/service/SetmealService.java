package com.sky.service;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.result.PageResult;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;

import java.util.List;

public interface SetmealService {
    SetmealVO selectSetmealByCategoryId(Long id);

    List<DishItemVO> selectDishesBySetmealId(Long id);

    SetmealDTO addSetmeal(SetmealDTO setmealDTO);

    PageResult<Setmeal> pageSelect(SetmealPageQueryDTO setmealPageQueryDTO);

    SetmealDTO updateSetmeal(SetmealDTO setmealDTO);

    void updateSetmealStatus(String status, String id);

    void deleteSetmeals(String ids);
}
