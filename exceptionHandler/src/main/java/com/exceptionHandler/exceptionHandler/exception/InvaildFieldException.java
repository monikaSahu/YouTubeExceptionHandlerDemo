package com.exceptionHandler.exceptionHandler.exception;

public class InvaildFieldException  extends RuntimeException{

    private static final long serialVersionUID = 1L;
    private String message;

    public InvaildFieldException(String message) {

        this.setMessage(message);
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
