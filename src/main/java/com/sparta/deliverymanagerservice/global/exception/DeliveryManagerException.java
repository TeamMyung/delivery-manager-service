package com.sparta.deliverymanagerservice.global.exception;

import com.sparta.deliverymanagerservice.global.response.ErrorCode;
import lombok.Getter;

@Getter
public class DeliveryManagerException extends RuntimeException {
    private final ErrorCode errorCode;

    public DeliveryManagerException(ErrorCode errorCode) {
        super(errorCode.getDetails());
        this.errorCode = errorCode;
    }
}
