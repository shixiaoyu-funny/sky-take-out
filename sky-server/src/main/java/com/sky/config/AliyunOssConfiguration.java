package com.sky.config;

import com.sky.properties.AliOssProperties;
import com.sky.utils.AliOssUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class AliyunOssConfiguration {
    @Bean//保证在每一次启动项目之后都会创建一个AliOssUtil对象，确保项目的高效性
    @ConditionalOnMissingBean//只会在没有这个Bean对象时才会创建
    public AliOssUtil aliOssUtil(AliOssProperties aliOssProperties){
        log.info("开始创建阿里云文件上传客户端的工具类对象：{}",aliOssProperties);
        return new AliOssUtil(aliOssProperties.getEndpoint()
                , aliOssProperties.getBucketName()
                , aliOssProperties.getRegion());
    }
}
