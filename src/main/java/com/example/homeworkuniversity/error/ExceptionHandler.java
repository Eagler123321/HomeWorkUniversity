package com.example.homeworkuniversity.error;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandler {
    @org.springframework.web.bind.annotation.ExceptionHandler(BadWordException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorDto handlerFirstException(){
        return new ErrorDto(400, "FUCK YOU");
    }
 }
