package com.exceptionHandler.exceptionHandler.exception;

public class NoProductFoundException extends RuntimeException{

    public NoProductFoundException(String msg){
        super(msg);
    }
}
