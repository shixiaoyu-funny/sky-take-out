package com.sky.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;

@Configuration
public class CacheConfiguration {
    // 缓存管理器1：TTL 1小时（用于菜品缓存）
    @Bean(name = "redisCacheManager1h")
    @Primary
    // 缓存管理器1：TTL 1小时（用于菜品缓存）
    public RedisCacheManager redisCacheManager1h(RedisConnectionFactory factory) {
        // 1. 创建 ObjectMapper 实例，手动注册 JavaTimeModule（处理 LocalDateTime 等时间类型）
        ObjectMapper objectMapper = new ObjectMapper();
        // 注册 Java 8 时间模块，解决 LocalDateTime/ LocalDate 序列化问题
        objectMapper.registerModule(new JavaTimeModule());
        // 可选：关闭 Jackson 的 "FAIL_ON_UNKNOWN_PROPERTIES"，避免反序列化时因未知字段报错
        objectMapper.configure(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        // 2. 用自定义的 ObjectMapper 初始化 GenericJackson2JsonRedisSerializer
        GenericJackson2JsonRedisSerializer valueSerializer = new GenericJackson2JsonRedisSerializer(objectMapper);
        RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofHours(1)) // TTL 1小时（设置键的过期时间）
                .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))//设置键的序列化器
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(valueSerializer));//设置值的序列化器
        return RedisCacheManager.builder(factory)//设置redis连接工厂
                .cacheDefaults(config)//利用上面构造的config作为默认的缓存规则
                .build();
    }
}
