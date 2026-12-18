package com.demo.first.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.*;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<List<String>> IllegalArgumentExceptionHandler(IllegalArgumentException exception)
    {
        List<String>exceptionList=new ArrayList<>();
        exceptionList.add(exception.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionList);

    }
    @ExceptionHandler(InvalidUserException.class)
    public ResponseEntity<List<String>>InvalidUserExceptionHandler(InvalidUserException invalidUserException)
    {
        ArrayList<String>exceptionList=new ArrayList<>();
        exceptionList.add(invalidUserException.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exceptionList);

    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>>GeneralizeExceptionHandler(Exception exception)
    {
        Map<String,Object> exceptionResponse=new HashMap<>();
        exceptionResponse.put("message",exception.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exceptionResponse);

    }


}
