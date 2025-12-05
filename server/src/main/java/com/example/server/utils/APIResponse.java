package com.example.server.utils;

import lombok.Data;
import org.springframework.http.HttpStatus;
@Data
public class APIResponse {
    private String Message;
    private Object data;
    private boolean error;
    private HttpStatus status;

    public APIResponse(String message, HttpStatus status) {
        Message = message;
        this.status = status;
    }

    public APIResponse(String message, Object data, HttpStatus status) {
        Message = message;
        this.data = data;
        this.status = status;
    }

    public APIResponse(String message, boolean error, HttpStatus status) {
        Message = message;
        this.error = error;
        this.status = status;
    }
}
