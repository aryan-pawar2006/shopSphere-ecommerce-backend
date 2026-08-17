package com.aryan.ecommarsebackend.exception;

import jakarta.validation.constraints.NotBlank;
import jdk.jfr.Category;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class GlobalExceptionHandler {
    @ExceptionHandler(ProductNotFoundexception.class)
    public ResponseEntity<ErrorResponse> productNotFoundException(ProductNotFoundexception ex)
    {
        ErrorResponse error=new ErrorResponse();

        error.setMessage(ex.getMessage());
        error.setStatusCode(404);
        error.setTimeStamp(LocalDateTime.now());

return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

    }

    @ExceptionHandler(CartNotFoundException.class)
    public ResponseEntity<ErrorResponse> cartNotFoundException(CartNotFoundException ex)
    {
        ErrorResponse error=new ErrorResponse();
        error.setMessage(ex.getMessage());
        error.setTimeStamp(LocalDateTime.now());
        error.setStatusCode(404);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ErrorResponse> categoryNotFoundException(CategoryNotFoundException ex)
    {
        ErrorResponse error=new ErrorResponse();

        error.setMessage(ex.getMessage());
        error.setStatusCode(404);
        error.setTimeStamp(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorResponse> orderNotFoundException(OrderNotFoundException ex)
    {
        ErrorResponse error=new ErrorResponse();

        error.setTimeStamp(LocalDateTime.now());
        error.setMessage(ex.getMessage());
        error.setStatusCode(404);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationException(MethodArgumentNotValidException ex)
    {
        Map<String,String> errors=new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error->{
            errors.put(error.getField(),error.getDefaultMessage());
        });
        return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
    }


}
