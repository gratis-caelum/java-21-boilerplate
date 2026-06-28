package com.example.boilerplate.global.error;

import com.example.boilerplate.global.common.ApiResponse;
import com.example.boilerplate.global.error.exception.CustomException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;


@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    // 1. Handle intentional business exceptions (e.g., USER_NOT_FOUND, EMAIL_DUPLICATION)
    @ExceptionHandler(CustomException.class)
    protected ResponseEntity<ApiResponse<String>> handleCustomException(CustomException e) {
        log.warn("CustomException occurred: {}", e.getErrorCode().getMessage());
        ErrorCode errorCode = e.getErrorCode();

        ApiResponse<String> response = new ApiResponse<>(
                false,
                errorCode.getMessage(),
                errorCode.getCode(), // Error code string (e.g., "U002") goes into data slot
                LocalDateTime.now()
        );
        return new ResponseEntity<>(response, errorCode.getStatus());
    }

    // 2. Handle @Valid validation failures (e.g., invalid email format, missing required fields)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    protected ResponseEntity<ApiResponse<String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        log.error("MethodArgumentNotValidException occurred", e);
        String bindingMessage = e.getBindingResult().getFieldError().getDefaultMessage();

        ApiResponse<String> response = new ApiResponse<>(
                false,
                bindingMessage,
                ErrorCode.INVALID_INPUT_VALUE.getCode(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(response, ErrorCode.INVALID_INPUT_VALUE.getStatus());
    }

    // 3. Handle incorrect HTTP Methods (e.g., sending a GET request to a POST endpoint)
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    protected ResponseEntity<ApiResponse<String>> handleHttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException e) {
        log.error("HttpRequestMethodNotSupportedException occurred", e);

        ApiResponse<String> response = new ApiResponse<>(
                false,
                e.getMessage(),
                ErrorCode.METHOD_NOT_ALLOWED.getCode(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(response, ErrorCode.METHOD_NOT_ALLOWED.getStatus());
    }

    // 4. Handle method argument type mismatches (e.g., passing text into a numeric ID path variable)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    protected ResponseEntity<ApiResponse<String>> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {
        log.error("MethodArgumentTypeMismatchException occurred", e);

        ApiResponse<String> response = new ApiResponse<>(
                false,
                e.getMessage(),
                ErrorCode.INVALID_INPUT_VALUE.getCode(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(response, ErrorCode.INVALID_INPUT_VALUE.getStatus());
    }
    // 5. Handle missing static resources or unmapped endpoints (Modern Spring 404 handling)
    @ExceptionHandler(NoResourceFoundException.class)
    protected ResponseEntity<ApiResponse<String>> handleNoResourceFoundException(NoResourceFoundException e) {
        // Log as WARN instead of ERROR since 404 is a client side mistake, not a server fault
        log.warn("NoResourceFoundException occurred: {}", e.getMessage());
        ErrorCode errorCode = ErrorCode.RESOURCE_NOT_FOUND;

        ApiResponse<String> response = new ApiResponse<>(
                false,
                errorCode.getMessage(),
                errorCode.getCode(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(response, errorCode.getStatus());
    }

    // 6. The final line of defense: Handle all unexpected server errors (500 Internal Server Error)
    @ExceptionHandler(Exception.class)
    protected ResponseEntity<ApiResponse<String>> handleException(Exception e) {
        log.error("Unhandled Exception occurred!", e);
        ErrorCode errorCode = ErrorCode.INTERNAL_SERVER_ERROR;

        ApiResponse<String> response = new ApiResponse<>(
                false,
                errorCode.getMessage(),
                errorCode.getCode(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(response, errorCode.getStatus());
    }
}
