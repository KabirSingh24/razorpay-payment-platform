package com.prod_backend.razorpay.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler extends Exception{

    @ExceptionHandler(DuplicateResourceException.class)
    private ResponseEntity<ErrorResponse> DuplicateResourceException(DuplicateResourceException exception){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                ErrorResponse.of(exception.getErrorCode(),exception.getMessage())
        );
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    private ResponseEntity<ErrorResponse> ResourceNotFoundException(ResourceNotFoundException exception){
        String errorCode= exception.getResourceName().toUpperCase()+"_NOT_FOUND";
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                ErrorResponse.of(errorCode, exception.getMessage())
        );
    }


}
