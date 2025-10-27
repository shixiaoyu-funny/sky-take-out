package com.sky.service;

public interface ShopService {
    /**
     * 修改营业状态
     * @param status
     */
    void changeStatus(Integer status);

    /**
     * 获取店铺营业状态
     * @return
     */
    Integer getStatus();
}
