package com.akrishtYadav.vercelUploadService.redis;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {

    private static final String QUEUE_NAME = "build-queue";

    private final StringRedisTemplate redis;

    public RedisService(StringRedisTemplate redis) {
        this.redis = redis;
    }

    public void save(String id) {
        redis.opsForList().leftPush(QUEUE_NAME, id);
    }

    public String get() {
        return redis.opsForList().rightPop(QUEUE_NAME);
    }
}