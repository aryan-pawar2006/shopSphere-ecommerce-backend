package com.aryan.ecommarsebackend.exception;

import java.time.LocalDateTime;

public class ErrorResponse {
    //this is central class which will is actually send responses for every exception in our project:
    private LocalDateTime timeStamp;
    private Integer statusCode;
    private String message;

    public ErrorResponse()
    {

    }
    public ErrorResponse(LocalDateTime timeStamp, Integer statusCode, String message) {
        this.timeStamp = timeStamp;
        this.statusCode = statusCode;
        this.message = message;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public String getMessage() {
        return message;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
