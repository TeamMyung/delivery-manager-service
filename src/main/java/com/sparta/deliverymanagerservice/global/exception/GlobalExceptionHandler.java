package com.sparta.deliverymanagerservice.global.exception;

import com.sparta.deliverymanagerservice.global.response.ApiResponse;
import com.sparta.deliverymanagerservice.global.response.ErrorCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.sparta.deliverymanagerservice.global.response.ErrorCode.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DeliveryManagerException.class)
    public ResponseEntity<ApiResponse> handleUserException(DeliveryManagerException e) {
        ErrorCode errorCode = e.getErrorCode();
        return ResponseEntity
                .status(errorCode.getStatus())
                .body(new ApiResponse<>(errorCode));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalArgument(IllegalArgumentException e) {
        return ResponseEntity
                .badRequest()
                .body(new ApiResponse<>(DELIVERY_MANAGER_BAD_REQUEST));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalState(IllegalStateException e) {
        return ResponseEntity
                .status(DELIVERY_MANAGER_CONFLICT.getStatus())
                .body(new ApiResponse<>(DELIVERY_MANAGER_CONFLICT));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception e) {
        e.printStackTrace();
        return ResponseEntity
                .status(DELIVERY_MANAGER_INTERNAL_SERVER_ERROR.getStatus())
                .body(new ApiResponse<>(DELIVERY_MANAGER_INTERNAL_SERVER_ERROR));
    }
}