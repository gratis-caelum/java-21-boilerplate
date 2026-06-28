package com.example.boilerplate.global.error;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    // ==========================================
    // 1. Common (Global/Common Errors: C)
    // ==========================================
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "C001", "Invalid input value."),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "C002", "HTTP method not supported."),
    ENTITY_NOT_FOUND(HttpStatus.NOT_FOUND, "C003", "Target entity could not be found."),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C004", "Internal server error occurred."),
    INVALID_TYPE_VALUE(HttpStatus.BAD_REQUEST, "C005", "Data type is invalid."),
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "C006", "Requested resource could not be found."),

    // ==========================================
    // 2. Authentication & Authorization (Auth Errors: A)
    // ==========================================
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "A001", "Authentication credentials are invalid."),
    TOKEN_EXPIRED(HttpStatus.UNAUTHORIZED, "A002", "Token has expired."),
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "A003", "Token is invalid or corrupted."),
    FORBIDDEN(HttpStatus.FORBIDDEN, "A004", "Access denied. You do not have permission."),

    // ==========================================
    // 3. User Domain (User Domain Errors: U)
    // ==========================================
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "U001", "User does not exist."),
    EMAIL_DUPLICATION(HttpStatus.BAD_REQUEST, "U002", "Email is already in use."),
    NICKNAME_DUPLICATION(HttpStatus.BAD_REQUEST, "U003", "Nickname is already in use."),
    LOGIN_FAILED(HttpStatus.BAD_REQUEST, "U004", "Incorrect ID or password.");

    // (Expand other domains below as needed, e.g., Payment: P, Product: G)

    private final HttpStatus status;
    private final String code;
    private final String message;
}
