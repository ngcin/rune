package com.ngcin.rune.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCode {

    SUCCESS(200, "success"),
    FAIL(400, "fail"),
    UNAUTHORIZED(401, "unauthorized"),
    FORBIDDEN(403, "forbidden"),
    NOT_FOUND(404, "not found"),
    INTERNAL_ERROR(500, "internal server error"),

    VALIDATION_ERROR(400, "validation error"),
    USER_NOT_FOUND(404, "user not found"),
    USER_PASSWORD_ERROR(400, "password error"),
    USER_DISABLED(403, "user disabled"),

    WORKSPACE_NOT_FOUND(404, "workspace not found"),

    MODEL_NOT_FOUND(404, "model not found"),

    APP_NOT_FOUND(404, "app not found"),

    KNOWLEDGE_NOT_FOUND(404, "knowledge not found");

    private final Integer code;
    private final String message;
}
