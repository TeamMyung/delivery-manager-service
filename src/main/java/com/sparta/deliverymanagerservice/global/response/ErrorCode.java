package com.sparta.deliverymanagerservice.global.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {

    // delivery
    DELIVERY_MANAGER_NOT_FOUND(6501, HttpStatus.NOT_FOUND, "배송 담당자를 찾을 수 없습니다."),
    DELIVERY_MANAGER_DUPLICATED(6502, HttpStatus.BAD_REQUEST, "이미 등록된 배송 담당자입니다."),
    DELIVERY_MANAGER_HUB_ID_REQUIRED(6503, HttpStatus.BAD_REQUEST, "허브 아이디가 누락되었습니다."),
    DELIVERY_MANAGER_INVALID_POINTER(6504, HttpStatus.BAD_REQUEST, "포인터가 유효하지 않습니다."),

    DELIVERY_MANAGER_BAD_REQUEST(6997, HttpStatus.BAD_REQUEST, "잘못된 요청입니다."),
    DELIVERY_MANAGER_CONFLICT(6998, HttpStatus.CONFLICT, "비즈니스 로직 수행 중 예외가 발생했습니다."),
    DELIVERY_MANAGER_INTERNAL_SERVER_ERROR(6999, HttpStatus.INTERNAL_SERVER_ERROR, "배송 담당자 서비스 실행 중 서버에 문제가 발생했습니다.");

    private final int code;
    private final HttpStatus status;
    private final String details;
}
