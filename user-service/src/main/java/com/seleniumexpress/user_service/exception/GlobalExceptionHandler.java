package com.seleniumexpress.user_service.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.seleniumexpress.user_service.models.APIError;

import jakarta.servlet.http.HttpServletRequest;



@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIError> handleRunTimeException(ResourceNotFoundException ex, HttpServletRequest request) {
        // Lógica para tratar ResourceNotFoundException globalmente

        HttpStatus status = HttpStatus.NOT_FOUND;
        APIError apiError = new APIError(LocalDateTime.now(), 
        status.value(), 
        status.name(), 
        ex.getMessage(), 
        request.getRequestURI());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);
    }


    //nao esta sendo usado no momento, mas pode ser util futuramente // exemplo de como tratar outras excecoes globalmente
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<APIError> handleNullPointerException(NullPointerException ex, HttpServletRequest request) {
        // Lógica para tratar NullPointerException globalmente

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        APIError apiError = new APIError(
        LocalDateTime.now(), 
        status.value(), 
        "A null pointer exception occurred.",
        "Something went wrong internally.", 
        request.getRequestURI());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiError);
    }

    @ExceptionHandler(Exception.class)
        public ResponseEntity<APIError> handleGenericException(
        Exception ex,
        HttpServletRequest request) {

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        APIError apiError = new APIError(
            LocalDateTime.now(),
            status.value(),
            "Internal Server Error",
            "Something went wrong. Please contact support.",
            request.getRequestURI()
    );

    return ResponseEntity.status(status).body(apiError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIError> handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        // Lógica para tratar ResourceNotFoundException globalmente

        HttpStatus status = HttpStatus.BAD_REQUEST;
        APIError apiError = new APIError(LocalDateTime.now(), 
        status.value(), 
        status.name(), 
        ex.getBindingResult().getFieldError().getDefaultMessage(), 
        request.getRequestURI());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

}

