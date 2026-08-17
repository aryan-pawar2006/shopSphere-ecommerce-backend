package com.aryan.ecommarsebackend.exception;

import com.aryan.ecommarsebackend.dto.ProductResponseDTO;

public class ProductNotFoundexception extends RuntimeException{
    public ProductNotFoundexception(String message)
    {
        super(message);
    }
}
