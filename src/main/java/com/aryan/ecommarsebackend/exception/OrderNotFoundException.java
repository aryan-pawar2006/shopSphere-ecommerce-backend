package com.aryan.ecommarsebackend.exception;

public class OrederNotFoundException extends RuntimeException{
    public OrederNotFoundException(String message)
    {
        super(message);
    }
}
