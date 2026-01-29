package com.exceptionHandler.exceptionHandler.controller;

import com.exceptionHandler.exceptionHandler.exception.InvaildFieldException;
import com.exceptionHandler.exceptionHandler.model.Student;
import com.exceptionHandler.exceptionHandler.service.StudentService;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    @PostMapping("/")
    public ResponseEntity<Boolean> saveStudentInformation(@RequestBody Student student){
        if(StringUtils.isBlank(student.getLastName())){
            throw new InvaildFieldException("Last Name is a required field");
        }
        //return "Data is saved!!!";
        boolean isSaved = studentService.save(student);
        return  new ResponseEntity<>(isSaved, HttpStatus.OK);
    }

//    @ExceptionHandler
//    public String handleInvalidFieldExcaption(InvaildFieldException exception){
//        return exception.getMessage();
//    }

}
