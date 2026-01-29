package com.app.ecom_application_microservices.exceptionHandler;

import com.app.ecom_application_microservices.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class UserExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String , HttpStatus>> handleResourceNotFoundException(ResourceNotFoundException ex) {
        Map<String , HttpStatus> map = new HashMap<>();
        map.put(ex.getMessage(), ex.getStatus());
        return new ResponseEntity<>(map , ex.getStatus());
    }
}
