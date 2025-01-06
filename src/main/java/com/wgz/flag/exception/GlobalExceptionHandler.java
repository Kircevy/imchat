package com.wgz.flag.exception;

import com.wgz.flag.common.Result;
import com.wgz.flag.common.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;

/**
 * 全局异常处理器
 * 统一处理系统中的异常，返回友好的错误信息
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * 处理业务异常
     */
    @ExceptionHandler(BaseException.class)
    public Result<?> handleBaseException(BaseException e) {
        log.error("异常信息：{}", e.getMessage());
        return Result.error(e.getMessage());
    }

//    /**
//     * 处理系统异常
//     */
//    @ExceptionHandler(Exception.class)
//    public Result<?> handleException(Exception e) {
//        log.error("系统异常：{}", e.getMessage());
//        return Result.error(ResultCode.SYSTEM_ERROR.getMessage());
//    }
}