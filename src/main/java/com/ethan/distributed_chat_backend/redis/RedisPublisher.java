package com.ethan.distributed_chat_backend.redis;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisPublisher {

    private static final String CHANNEL = "chat";

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisPublisher(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void publish(RedisMessage message) {
        redisTemplate.convertAndSend(CHANNEL, message);
    }
}
