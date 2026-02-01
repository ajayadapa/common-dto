package com.digitalbank.common.exception;

public class IdempotencyCheckException  extends RuntimeException{
    public IdempotencyCheckException(String userId){
        super(userId);
    }
}

