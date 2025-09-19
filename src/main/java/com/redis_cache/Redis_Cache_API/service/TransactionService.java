package com.redis_cache.Redis_Cache_API.service;

import com.redis_cache.Redis_Cache_API.dto.Transaction;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class TransactionService {


    private final RedisTemplate<String,Object> redisTemplate;

    public TransactionService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }


    public Transaction getFromDb(int transactionId){

        System.out.println("******** Fetch from database **********");

        return new Transaction(transactionId,100 * transactionId,transactionId * 10);
    }


    public Transaction getTransactionById(int transactionId){

        String key = "transaction::"+transactionId;

        // 1 : check in redis

        Object cacheable = redisTemplate.opsForValue().get(key);

        if(cacheable != null && cacheable instanceof Transaction){
            System.err.println("***** Fetch from Redis ********");
            return (Transaction) cacheable;
        }

        // 2 fetch from db
        Transaction transactionDb = getFromDb(transactionId);

        // 3 store in redis

        redisTemplate.opsForValue().set(key,transactionDb, Duration.ofSeconds(30));

        return transactionDb;
    }
}
