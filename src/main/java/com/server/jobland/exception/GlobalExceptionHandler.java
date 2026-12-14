package com.server.jobland.exception;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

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

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Object> handleResponseStatusException(ResponseStatusException ex) {
        int statusCode = HttpStatus.BAD_REQUEST.value();
        String statusMessage = ex.getReason() != null ? ex.getReason() : ex.getMessage();

        return ResponseEntity.status(statusCode).body(ApiResponse.error(statusCode, statusMessage));

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneralException(Exception ex) {
        int errorCode = HttpStatus.BAD_REQUEST.value();
        String errorMessage = ex.getMessage() != null ? ex.getMessage() : AppErrors.SOMETHING_WENT_WRONG;

        return ResponseEntity.status(errorCode).body(ApiResponse.error(errorCode, errorMessage));
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Object> handleAccessDeniedException(AccessDeniedException ex) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || auth instanceof AnonymousAuthenticationToken) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED.value())
                    .body(ApiResponse.error(HttpStatus.UNAUTHORIZED.value(), AppErrors.UNAUTHENTICATED));

        }
        return ResponseEntity.status(HttpStatus.FORBIDDEN.value())
                .body(ApiResponse.error(HttpStatus.FORBIDDEN.value(), AppErrors.ACCESS_DENIED));

    }

}
