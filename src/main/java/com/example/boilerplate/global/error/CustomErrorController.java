package com.example.boilerplate.global.error;

import com.example.boilerplate.global.common.ApiResponse;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class CustomErrorController implements ErrorController {
    @RequestMapping("/error")
    public ResponseEntity<ApiResponse<String>> handleError(HttpServletRequest request) {
        // Retrieve the HTTP status code from the servlet container
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());
            // 1. Handle 404 Not Found completely
            if (statusCode == HttpStatus.NOT_FOUND.value()) {
                ApiResponse<String> response = new ApiResponse<>(
                        false,
                        ErrorCode.RESOURCE_NOT_FOUND.getMessage(),
                        ErrorCode.RESOURCE_NOT_FOUND.getCode(),
                        LocalDateTime.now()
                );
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            }
            // 2. Handle 401 Unauthorized from Filter layer (Security, JWT)
            if (statusCode == HttpStatus.UNAUTHORIZED.value()) {
                ApiResponse<String> response = new ApiResponse<>(
                        false,
                        ErrorCode.UNAUTHORIZED.getMessage(),
                        ErrorCode.UNAUTHORIZED.getCode(),
                        LocalDateTime.now()
                );
                return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
            }
            // 3. Handle 403 Forbidden from Filter layer
            if (statusCode == HttpStatus.FORBIDDEN.value()) {
                ApiResponse<String> response = new ApiResponse<>(
                        false,
                        ErrorCode.FORBIDDEN.getMessage(),
                        ErrorCode.FORBIDDEN.getCode(),
                        LocalDateTime.now()
                );
                return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
            }
        }
        // 4. Default fallback : 500 Internal Server Error
        ApiResponse<String> response = new ApiResponse<>(
                false,
                ErrorCode.INTERNAL_SERVER_ERROR.getMessage(),
                ErrorCode.INTERNAL_SERVER_ERROR.getCode(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
