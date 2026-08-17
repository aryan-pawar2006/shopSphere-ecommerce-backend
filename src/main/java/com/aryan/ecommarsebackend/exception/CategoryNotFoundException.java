package com.aryan.ecommarsebackend.exception;

public class CategoryNotFoundException extends RuntimeException{
    public CategoryNotFoundException(String message)
    {
        super(message);
    }
}
