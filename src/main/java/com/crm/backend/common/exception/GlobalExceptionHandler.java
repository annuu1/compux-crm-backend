package com.crm.backend.common.exception;

import com.crm.backend.common.response.ApiResponse;
import com.crm.backend.common.response.ApiStatus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleResourceNotFound(ResourceNotFoundException ex) {
        ApiStatus status = new ApiStatus(
            false,
            0,
            ex.getMessage()
        );
        ApiResponse<Object> response = new ApiResponse<>(status, null);
        
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiResponse<Object>> handleResponseStatus(ResponseStatusException ex) {
        ApiStatus status = new ApiStatus(false, 0, ex.getReason());
        ApiResponse<Object> response = new ApiResponse<>(status, null);
        return new ResponseEntity<>(response, ex.getStatusCode());
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGenericException(Exception ex) {
        ApiStatus status = new ApiStatus(
            false,
            0,
            "An unexpected error occurred: " + ex.getMessage()
        );
        ApiResponse<Object> response = new ApiResponse<>(status, null);
        
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}