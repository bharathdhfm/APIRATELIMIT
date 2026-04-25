package com.surya.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RateLimiterService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    private static final int LIMIT = 5;

    public boolean isAllowed(String userId) {

        try {
            String key = "rate:" + userId;

            Long count = redisTemplate.opsForValue().increment(key);

            if (count == null) {
                return false;
            }

            if (count == 1) {
                redisTemplate.expire(key, Duration.ofMinutes(1));
            }

            System.out.println("User: " + userId + " Count: " + count);

            return count <= LIMIT;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
  
    public boolean isAllowed(String key, String role) {

        int LIMIT = role.equals("PREMIUM") ? 20 : 5;

        String redisKey = "rate:" + key;

        long now = System.currentTimeMillis();
        long window = 60 * 1000; // 60 sec

        // 🔥 Add current request timestamp
        redisTemplate.opsForZSet().add(redisKey, String.valueOf(now), now);

        // 🔥 Remove old requests (outside window)
        redisTemplate.opsForZSet().removeRangeByScore(redisKey, 0, now - window);

        // 🔥 Count requests in window
        Long count = redisTemplate.opsForZSet().zCard(redisKey);

        // 🔥 Set expiry
        redisTemplate.expire(redisKey, Duration.ofMinutes(1));

        return count != null && count <= LIMIT;
    }
}
