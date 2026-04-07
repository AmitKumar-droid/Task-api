package com.jspiders.taskapi.Errors;

public class InvalidEmailException extends RuntimeException {

    public  InvalidEmailException(String message){
        super (message);
    }

}
