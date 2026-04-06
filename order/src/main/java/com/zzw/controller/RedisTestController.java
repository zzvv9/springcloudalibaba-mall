package com.zzw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author ZZW
 * @date 2026/4/6
 * @description
 */
@RestController("/redis")
public class RedisTestController {

    @Autowired private StringRedisTemplate stringRedisTemplate;
    @GetMapping("/test-redis")
    public String testRedis() {
        try {
            // 存入数据
            stringRedisTemplate.opsForValue().set("test-key", "Hello Redis!");
            // 读取数据
            String value = stringRedisTemplate.opsForValue().get("test-key");
            return "Redis 连接成功！读取到值：" + value;
        } catch (Exception e) {
            return "Redis 连接失败：" + e.getMessage();
        }
    }
}
