package com.sky.service.impl;

import com.sky.service.ShopService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ShopServiceImpl implements ShopService {
    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 修改店铺营业状态
     * @param status
     */
    @Override
    public void changeStatus(Integer status) {
        redisTemplate.opsForValue().set("SHOP_STATUS",status);
    }

    /**
     * 获取店铺营业状态
     * @return
     */
    @Override
    public Integer getStatus() {
        return (Integer) redisTemplate.opsForValue().get("SHOP_STATUS");
    }
}
