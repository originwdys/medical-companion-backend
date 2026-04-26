package com.escort.exception;

import com.escort.common.Result;
import com.escort.enums.ResultCodeEnum;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BizException.class)
    public Result<?> handleBiz(BizException e) {
        return new Result<>(e.getCode(), e.getMessage(), null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> validException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldError() == null ? ResultCodeEnum.PARAM_ERROR.getMessage()
                : e.getBindingResult().getFieldError().getDefaultMessage();
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));
        return Result.fail(ResultCodeEnum.PARAM_ERROR, message, errors);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public Result<?> handleConstraintViolation(ConstraintViolationException e) {
        String message = e.getMessage() == null ? ResultCodeEnum.PARAM_ERROR.getMessage() : e.getMessage();
        return Result.fail(ResultCodeEnum.PARAM_ERROR, message);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public Result<?> handleMissingParam(MissingServletRequestParameterException e) {
        return Result.fail(ResultCodeEnum.PARAM_ERROR, "缺少参数: " + e.getParameterName());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Result<?> handleNotReadable(HttpMessageNotReadableException e) {
        return Result.fail(ResultCodeEnum.PARAM_ERROR, "请求体解析失败");
    }

    @ExceptionHandler(Exception.class)
    public Result<?> handle(Exception e) {
        return Result.fail(ResultCodeEnum.SYSTEM_ERROR, e.getMessage());
    }
}
