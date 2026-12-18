package com.demo.first.exception;

public class InvalidUserException extends RuntimeException{
    public InvalidUserException(String message)
    {
        super(message);
    }

}
