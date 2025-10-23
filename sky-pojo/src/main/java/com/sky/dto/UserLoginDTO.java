package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * C端用户登录（微信小程序）
 */
@Data
public class UserLoginDTO implements Serializable {

    private String code;

}
