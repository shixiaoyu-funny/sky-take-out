package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.annotation.DeleteCache;
import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.entity.SetmealDish;
import com.sky.enumeration.CategoryType;
import com.sky.mapper.SetmealMapper;
import com.sky.result.PageResult;
import com.sky.service.SetmealService;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
@Slf4j
@CacheConfig(cacheNames = "setmealCache",cacheManager = "redisCacheManager1h")
public class SetmealServiceImpl implements SetmealService {
    @Autowired
    private SetmealMapper setmealMapper;

    /**
     * 根据分类id查询套餐
     * @param id
     * @return
     */
    @Cacheable(key="'setmeal_category_'+#p0")
    @Override
    public SetmealVO selectSetmealByCategoryId(Long id) {
        SetmealVO setmealVO = setmealMapper.selectSetmealByCategoryId(id);
        log.info("查找结果：{}",setmealVO);
        return setmealVO;
    }

    /**
     * 根据套餐id查询包含的菜品
     * @param id
     * @return
     */
    @Cacheable(key="'setmeal_'+#p0")
    @Override
    public List<DishItemVO> selectDishesBySetmealId(Long id) {
        List<DishItemVO> setmealDishes=setmealMapper.selectDishesBySetmealId(id);
        return setmealDishes;
    }

    /**
     * 添加套餐
     * @param setmealDTO
     */
    @Transactional
    @DeleteCache(value= CategoryType.SETMEAL)
    @Override
    public SetmealDTO addSetmeal(SetmealDTO setmealDTO) {
        //添加套餐
        setmealMapper.addSetmeal(setmealDTO);
        //添加菜品
        List<SetmealDish> setmealDishes = setmealDTO.getSetmealDishes();
        for(SetmealDish setmealDish:setmealDishes){
            setmealDish.setSetmealId(setmealDTO.getId());
            setmealMapper.addDishes(setmealDish);
        }
        return setmealDTO;
    }

    /**
     * 分页查询
     * @param setmealPageQueryDTO
     * @return
     */
    @Override
    public PageResult<Setmeal> pageSelect(SetmealPageQueryDTO setmealPageQueryDTO) {
        PageHelper.startPage(setmealPageQueryDTO.getPage(),setmealPageQueryDTO.getPageSize());
        List<Setmeal> setMeals=setmealMapper.pageSelect(setmealPageQueryDTO);
        Page<Setmeal> p=(Page<Setmeal>) setMeals;
        return new PageResult<Setmeal>(p.getTotal(),p.getResult());
    }

    /**
     * 修改套餐
     * @param setmealDTO
     */
    @Transactional
    @DeleteCache(value= CategoryType.SETMEAL)
    @Override
    public SetmealDTO updateSetmeal(SetmealDTO setmealDTO) {
        //修改套餐
        setmealMapper.updateSetmeal(setmealDTO);
        //修改菜品
        for(SetmealDish setmealDish:setmealDTO.getSetmealDishes()){
            log.info("修改菜品：{}",setmealDish);
            setmealMapper.updateDish(setmealDish);
        }
        return setmealDTO;
    }

    /**
     * 修改套餐售卖状态
     * @param status
     * @param id
     */
    @DeleteCache(value= CategoryType.SETMEAL)
    @Override
    public void updateSetmealStatus(String status, String id) {
        setmealMapper.updateSetmealStatus(Integer.parseInt(status),Long.parseLong(id));
    }

    /**
     * 批量删除套餐
     * @param idsStr
     */
    @Transactional
    @DeleteCache(value= CategoryType.SETMEAL)
    @Override
    public void deleteSetmeals(String idsStr) {
        String[] splits = idsStr.split(",");
        int[] ids = Arrays.stream(splits).mapToInt(Integer::parseInt).toArray();
        for(int id:ids){
            //删除套餐
            setmealMapper.deleteSetmeal(id);
            //删除套餐菜品
            setmealMapper.deleteDishes(id);
        }
    }
}
