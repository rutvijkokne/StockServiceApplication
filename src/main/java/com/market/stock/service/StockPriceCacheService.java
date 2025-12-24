package com.market.stock.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class StockPriceCacheService {

    private static final String KEY_PREFIX = "stock:price:";

    private final RedisTemplate<String,Double> redisTemplate;

    public StockPriceCacheService(RedisTemplate<String, Double> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Double getPrice(String symbol){
        return redisTemplate.opsForValue().get(KEY_PREFIX + symbol);
    }

}
