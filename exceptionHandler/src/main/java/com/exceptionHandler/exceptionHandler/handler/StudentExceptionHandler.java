package com.exceptionHandler.exceptionHandler.handler;

import com.exceptionHandler.exceptionHandler.exception.InvaildFieldException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//@ControllerAdvice
//public class StudentExceptionHandler {
//    @ExceptionHandler
//    @ResponseBody
//    public String handleInvalidFieldException(InvaildFieldException exception){
//        return exception.getMessage();
//    }
//}
@RestControllerAdvice
public class StudentExceptionHandler {
    @ExceptionHandler
   // @ResponseBody
    public String handleInvalidFieldException(InvaildFieldException exception){
        return exception.getMessage();
    }
}
