package com.digitalbank.common.exception;

public class CustomerNotFoundException extends RuntimeException{
    public CustomerNotFoundException(String userId){
        super(userId);
    }
}
