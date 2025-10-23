package com.sky.mapper;

import com.sky.dto.UserLoginDTO;
import com.sky.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    /**
     * 微信登录
     * @param userLoginDTO
     */
    void login(UserLoginDTO userLoginDTO);

    User getUserInfo(String openid);

    void register(User userInfo);

    User getUserById(Long userId);
}
