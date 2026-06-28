package com.example.boilerplate.global.common;

import java.time.LocalDateTime;

public record ApiResponse<T> (
    boolean success,
    String message,
    T data,
    LocalDateTime timestamp
) {
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, "success", data, LocalDateTime.now());
    }

    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(true, "success", null, LocalDateTime.now());
    }
}
