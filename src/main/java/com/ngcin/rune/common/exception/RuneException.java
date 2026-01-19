package com.ngcin.rune.common.exception;

public class RuneException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private Integer code;

    public RuneException(String message) {
        super(message);
        this.code = 400;
    }

    public RuneException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    public RuneException(String message, Throwable cause) {
        super(message, cause);
        this.code = 400;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }
}
