package com.exceptionHandler.exceptionHandler.handler;

import com.exceptionHandler.exceptionHandler.exception.NoProductFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
@ControllerAdvice
public class ProductExceptionHandler {

    @ExceptionHandler(value = NoProductFoundException.class)
    public ResponseEntity<ApiError> handleNoProductFoundException(){
        ApiError error = new ApiError(400,"No Product Found", new Date());
        return new ResponseEntity<ApiError>(error, HttpStatus.BAD_REQUEST);
    }
}
