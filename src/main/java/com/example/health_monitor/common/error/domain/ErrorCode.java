package com.example.health_monitor.common.error.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.springframework.http.HttpStatus;

@RequiredArgsConstructor
@Getter
@ToString
public enum ErrorCode {
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "E001", "잘못된 입력값입니다."),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "E002", "지원하지 않는 HTTP 메소드입니다."),
    INVALID_TYPE_VALUE(HttpStatus.BAD_REQUEST, "E003", "요청 타입이 올바르지 않습니다."),
    DUPLICATE_KEY(HttpStatus.CONFLICT,"E004","중복된 정보입니다."),
    CONSTRAINT_VIOLATION(HttpStatus.BAD_REQUEST, "E005", "요청 조건을 만족하지 않습니다."),
    MISSING_REQUIRED_PARAMETER(HttpStatus.BAD_REQUEST, "E006", "필수 요청 파라미터가 누락되었습니다."),
    MISSING_REQUEST_BODY(HttpStatus.BAD_REQUEST, "E009", "요청 본문이 존재하지 않습니다."),
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "E007", "없는 정보 입니다."),
    FORBIDDEN(HttpStatus.FORBIDDEN, "C002", "접근 권한이 없습니다."),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C001", "서버 오류가 발생하였습니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;
}
