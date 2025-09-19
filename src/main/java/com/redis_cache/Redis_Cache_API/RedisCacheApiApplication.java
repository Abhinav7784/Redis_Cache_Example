package com.redis_cache.Redis_Cache_API;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// start redis - docker run --name redis-container -p 6379:6379 -d redis
@SpringBootApplication
public class RedisCacheApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisCacheApiApplication.class, args);
	}

}
