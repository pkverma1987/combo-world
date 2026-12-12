package com.combo.world.exception;

import org.springframework.http.HttpStatus;

import java.util.Map;

public class ExceptionResponse {

    private HttpStatus status;
    private String message;
    private Map<String, Object> details;

    public ExceptionResponse(HttpStatus status, String message, Map<String, Object> details) {
        this.status = status;
        this.message = message;
        this.details = details;
    }

    // Getters and Setters
    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Map<String, Object> getDetails() {
        return details;
    }

    public void setDetails(Map<String, Object> details) {
        this.details = details;
    }
}
