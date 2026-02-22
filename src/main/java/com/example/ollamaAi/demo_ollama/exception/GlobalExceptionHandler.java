package com.example.ollamaAi.demo_ollama.config.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MycustomException.class)
    public ResponseEntity<?> handleCustomeException(MycustomException ex){
        Map<String,String> map = new HashMap<>();
        map.put("error ", "custome Exception");
        map.put("message",ex.getMessage());
        return new ResponseEntity<>(ex, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        // Create a consistent error response format
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", "Invalid parameter");
        errorResponse.put("message", "Please check your input parameters");
        return ResponseEntity.badRequest().body(errorResponse);
    }

}
