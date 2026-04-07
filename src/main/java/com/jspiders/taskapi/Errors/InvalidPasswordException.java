package com.jspiders.taskapi.Errors;

public class InvalidPasswordException extends  RuntimeException{
    public  InvalidPasswordException(String message){
        super(message);
    }
}
