package com.app.ecom_application_microservices.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException {

    private String message;
    private HttpStatus status;

    public ResourceNotFoundException(String message, HttpStatus httpStatus) {
        this.message = message;
        this.status = httpStatus;
    }
}
