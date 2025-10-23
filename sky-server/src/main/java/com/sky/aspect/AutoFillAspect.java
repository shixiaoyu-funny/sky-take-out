package com.sky.aspect;

import com.sky.annotation.AutoFill;
import com.sky.context.GetBasedInfo;
import com.sky.enumeration.OperationType;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

//自定义切面，实现公共字段自动填充逻辑

@Aspect
@Component
@Slf4j
public class AutoFillAspect {
    @Pointcut("@annotation(com.sky.annotation.AutoFill)")
    public void autoFillPointCut() {
    }

    //前置通知，在通知中为公共字段赋值
    @Before("autoFillPointCut()")
    public void autoFill(JoinPoint joinPoint) {
        log.info("开始公共字段的自动填充...");
        //1.获取当前被拦截方法的数据库类型
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();//获取当前方法的方法签名对象（需要转成MethodSignature方法签名）
        AutoFill autoFill = methodSignature.getMethod().getAnnotation(AutoFill.class);//通过反射获得方法上注解的对象
        OperationType operationType = autoFill.value();//获取数据库操作类型
        //2.获取方法的形参
        Object[] args = joinPoint.getArgs();
        //保险
        if (args == null || args.length == 0) {
            return;
        }
        Object entity = args[0];//一定要保证需要填充的方法的形参第一位放的是需要被填充的类的对象
        //3.准备赋值的数据
        Long id = GetBasedInfo.getCurrentId();


        //4.根据当前不同的数据库操作类型，为对象的属性通过反射来赋值
        if (operationType == OperationType.INSERT) {
            try {
                //员工id填充
                Method setCreateUser = entity.getClass().getDeclaredMethod("setCreateUser", Long.class);
                setCreateUser.invoke(entity, id);
                Method setUpdateUser = entity.getClass().getDeclaredMethod("setUpdateUser", Long.class);
                setUpdateUser.invoke(entity, id);
            } catch (InvocationTargetException | IllegalAccessException e) {
                log.error("自动填充失败");
                throw new RuntimeException(e);
            } catch (NoSuchMethodException ne) {
                //用户id填充
                try {
                    Method setUserId = entity.getClass().getDeclaredMethod("setUserId", Long.class);
                    setUserId.invoke(entity, id);
                } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
                    throw new RuntimeException(e);
                }
            }
        } else {
            try {
                Method setUpdateUser = entity.getClass().getDeclaredMethod("setUpdateUser", Long.class);
                setUpdateUser.invoke(entity, id);
            } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
                log.error("自动填充失败");
                throw new RuntimeException(e);
            }
        }

    }
}
