package com.sky.aspect;

import com.sky.annotation.DeleteCache;
import com.sky.enumeration.CategoryType;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Set;

@Aspect
@Component
@Slf4j
public class DeleteCacheAspect {
    @Autowired
    private RedisTemplate redisTemplate;
    //切入点表达式
    @Pointcut("@annotation(com.sky.annotation.DeleteCache)")
    public void deleteCachePointcut(){}

    //后置通知：每次都对redis缓存进行删除
    @After("deleteCachePointcut()")
    public void deleteCache(JoinPoint joinPoint){
        MethodSignature methodSignature=(MethodSignature) joinPoint.getSignature();
        DeleteCache deleteCache = methodSignature.getMethod().getAnnotation(DeleteCache.class);
        CategoryType categoryType = deleteCache.value();
        if(categoryType==CategoryType.DISH){
            //批量删除（菜品）
            log.info("对mysql数据库进行了修改，正在删除缓存...");
            String keys="dishCache::dish_category_*";
            Set sets = redisTemplate.keys(keys);
            log.info(sets.toString());
            redisTemplate.delete(sets);
        }
        else{
            //批量删除（套餐）
            log.info("对mysql数据库进行了修改，正在删除缓存...");
            String keys1="setmealCache::setmeal_category_*";
            String keys2="setmealCache::setmeal_*";
            Set<String> sets1=redisTemplate.keys(keys1);
            Set<String> sets2=redisTemplate.keys(keys2);
            //合并两个集合并避免空指针
            if(sets1==null){
                redisTemplate.delete(sets2);
            }
            else if(sets2==null){
                redisTemplate.delete(sets1);
            }
            else{
                sets1.addAll(sets2);
                redisTemplate.delete(sets1);
            }
        }

    }

}
