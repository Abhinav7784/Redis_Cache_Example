package com.redis_cache.Redis_Cache_API.dto;

public class Transaction {

    private int transactionId;
    private int amount;
    private int unit;


    public Transaction() {
    }

    public Transaction(int transactionId, int amount, int unit) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.unit = unit;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int getUnit() {
        return unit;
    }

    public void setUnit(int unit) {
        this.unit = unit;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId=" + transactionId +
                ", amount=" + amount +
                ", unit=" + unit +
                '}';
    }
}
