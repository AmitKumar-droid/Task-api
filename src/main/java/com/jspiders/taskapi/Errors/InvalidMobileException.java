package com.jspiders.taskapi.Errors;


import org.springframework.web.bind.annotation.RestControllerAdvice;


public class InvalidMobileException extends RuntimeException {
    public  InvalidMobileException(String message){
        super(message);
    }
}
