package com.digitalbank.common.exception;

public class ConflictException extends RuntimeException {

    public ConflictException(String message){
        super(message);
    }
}
