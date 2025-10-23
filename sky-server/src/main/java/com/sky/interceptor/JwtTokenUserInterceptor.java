package com.sky.interceptor;

import com.sky.constant.JwtClaimsConstant;
import com.sky.context.GetBasedInfo;
import com.sky.properties.JwtProperties;
import com.sky.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
@Slf4j
public class JwtTokenUserInterceptor implements HandlerInterceptor {
    @Autowired
    private JwtProperties jwtProperties;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //判断当前拦截器拦截的是Controller的方法还是其他资源（如静态资源等）
        if(!(handler instanceof HandlerMethod)){
            return true;
        }

        // 关键：排除登录接口（无需Token）
        String requestURI = request.getRequestURI();
        if (requestURI.contains("/user/user/login")) { // 匹配登录接口路径
            return true; // 直接放行
        }

        //1. 从请求头中获取令牌
        String token=request.getHeader(jwtProperties.getUserTokenName());
        try {
            //2.校验令牌
            log.info("jwt校验：{}",token);
            //JwtUtil.parseJWT()检验不通过会主动抛出异常，这里的异常需要手动加入
            Claims claims = JwtUtil.parseJWT(jwtProperties.getUserSecretKey(), token);
            Long userId=Long.valueOf(claims.get(JwtClaimsConstant.USER_ID).toString());
            log.info("当前用户id：{}",userId);
            //设置当前线程的id
            GetBasedInfo.setCurrentId(userId);
            //3.放行
            return true;
        } catch (Exception e) {
            //JwtUtil.parseJWT()捕获到异常，说明校验未通过
            response.setStatus(401);
            return false;
        }


    }
}
