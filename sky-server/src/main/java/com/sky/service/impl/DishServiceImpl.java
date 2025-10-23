package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.annotation.DeleteCache;
import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.entity.DishFlavor;
import com.sky.mapper.DishMapper;
import com.sky.result.PageResult;
import com.sky.service.DishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import static com.sky.enumeration.CategoryType.DISH;

@Service
@Slf4j
@CacheConfig(cacheNames = "dishCache",cacheManager = "redisCacheManager1h")
public class DishServiceImpl implements DishService {
    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 新增菜品
     * @param dish
     */
    //添加事务注解，保证菜品和口味可以一起被提交（提交失败的时候二者都不提交，一起回滚）
    @Transactional
    @DeleteCache(value= DISH)
    @Override
    public DishDTO addDish(DishDTO dish) {
        dishMapper.addDish(dish);

        List<DishFlavor> dishFlavors=dish.getFlavors();
        for(DishFlavor df:dishFlavors){
            df.setDishId(dish.getId());
            //新增菜品时的口味做法配置
            dishMapper.addDishFlavor(df);
        }
        return dish;
    }

    /**
     * 分页获取菜品
     * @param dishPageQueryDTO
     * @return
     */

    @Override
    public PageResult<Dish> getDishes(DishPageQueryDTO dishPageQueryDTO) {
        PageHelper.startPage(dishPageQueryDTO.getPage(),dishPageQueryDTO.getPageSize());
        List<Dish> dishes = dishMapper.getDishes(dishPageQueryDTO);
        Page<Dish> p=(Page<Dish>) dishes;
        return new PageResult<Dish>(p.getTotal(),p.getResult());
    }

    /**
     * 修改菜品销售状态
     * @param dish
     */
    @DeleteCache(value= DISH)
    @Override
    public Dish updateStatus(Dish dish) {
        dishMapper.updateStatus(dish);
        return dish;
    }

    /**
     * 删除菜品
     * @param categoryIds
     */
    @DeleteCache(value= DISH)
    @Override
    public void deleteDishes(String[] categoryIds) {
        int[] ids = Arrays.stream(categoryIds).mapToInt(Integer::parseInt).toArray();
        for(int id:ids){
            dishMapper.deleteDishes(id);
        }
    }

    /**
     * 根据id查询菜品
     * @param idStr
     * @return
     */
    @Override
    public Dish selectDishById(String idStr) {
        Long id=Long.valueOf(idStr);
        log.info("正在查询id为{}的菜品信息",id);
        Dish dish=dishMapper.selectDishById(id);
        log.info("查询结果为{}",dish);
        return dish;
    }

    /**
     * 根据分类id查询菜品
     * @param categoryId
     * @return
     */
    @Cacheable(key="'dish_category_'+#p0")
    @Override
    public List<Dish> selectDishByCategory(String categoryId) {
        Long id = Long.valueOf(categoryId);
        log.info("正在查询id为{}的菜品信息",id);
        return dishMapper.selectDishByCategory(id);
    }

    /**
     * 修改菜品
     * @param dishDTO
     */
    @DeleteCache(value= DISH)
    @Override
    public DishDTO updateDish(DishDTO dishDTO) {
        dishMapper.updateDish(dishDTO);
        return dishDTO;
    }
}
