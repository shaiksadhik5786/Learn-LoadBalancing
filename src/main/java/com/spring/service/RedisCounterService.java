package com.spring.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisCounterService {

	private final StringRedisTemplate redisTemplate;

	public RedisCounterService(StringRedisTemplate redisTemplate) {

		this.redisTemplate = redisTemplate;
	}

	public Long incrementVisits() {

		return redisTemplate.opsForValue().increment("total_visits");
	}

	public String getVisits() {

		return redisTemplate.opsForValue().get("total_visits");
	}
}
