package com.escort.common;

import com.escort.enums.ResultCodeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result<T> {

    private Integer code;
    private String message;
    private T data;

    public static <T> Result<T> success(T data) {
        return new Result<>(ResultCodeEnum.SUCCESS.getCode(), ResultCodeEnum.SUCCESS.getMessage(), data);
    }

    public static Result<?> success() {
        return success(null);
    }

    public static <T> Result<T> fail(ResultCodeEnum codeEnum) {
        return new Result<>(codeEnum.getCode(), codeEnum.getMessage(), null);
    }

    public static <T> Result<T> fail(ResultCodeEnum codeEnum, String message) {
        return new Result<>(codeEnum.getCode(), message, null);
    }

    public static <T> Result<T> fail(ResultCodeEnum codeEnum, String message, T data) {
        return new Result<>(codeEnum.getCode(), message, data);
    }

    public static Result<?> fail(String msg) {
        return new Result<>(ResultCodeEnum.SYSTEM_ERROR.getCode(), msg, null);
    }
}
