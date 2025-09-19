package com.redis_cache.Redis_Cache_API.controller;

import com.redis_cache.Redis_Cache_API.dto.Transaction;
import com.redis_cache.Redis_Cache_API.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/transaction")
public class TransactionController {


    @Autowired
    private TransactionService transactionService;


    @GetMapping("{transactionId}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable int transactionId){

        Transaction result = transactionService.getTransactionById(transactionId);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

}
