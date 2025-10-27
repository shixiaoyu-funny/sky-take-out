package com.sky.mapper;

import com.sky.dto.UserLoginDTO;
import com.sky.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    /**
     * 获取用户信息
     * @param openid
     * @return
     */
    User getUserInfo(String openid);

    /**
     * 注册
     * @param userInfo
     */
    void register(User userInfo);

    /**
     * 根据id获取用户信息
     * @param userId
     * @return
     */
    User getUserById(Long userId);
}
