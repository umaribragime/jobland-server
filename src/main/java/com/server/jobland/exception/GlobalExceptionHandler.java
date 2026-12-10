package com.server.jobland.exception;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.server.jobland.dto.ApiResponse;
import com.server.jobland.lib.AppErrors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationException(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        int statusCode = HttpStatus.BAD_REQUEST.value();

        if (ex instanceof ErrorResponse errorResponse) {
            statusCode = errorResponse.getStatusCode().value();
        }

        return ResponseEntity.status(statusCode).body(ApiResponse.error(statusCode, errorMessage));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneralException(Exception ex) {
        int errorCode = HttpStatus.BAD_REQUEST.value();
        String errorMessage = ex.getMessage() != null ? ex.getMessage() : AppErrors.SOMETHING_WENT_WRONG;

        return ResponseEntity.status(errorCode).body(ApiResponse.error(errorCode, errorMessage));
    }
}
