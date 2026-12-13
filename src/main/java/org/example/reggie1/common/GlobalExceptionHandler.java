package org.example.reggie1.common;

import lombok.extern.slf4j.Slf4j;
import org.example.reggie1.Result.Result;
import org.example.reggie1.Result.ResultCode;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@ControllerAdvice
@ResponseBody
public class GlobalExceptionHandler {

    /**
     * 捕获自定义业务异常
     */
    @ExceptionHandler(CustomException.class)
    public Result<?> customExceptionHandler(CustomException ex){
        log.error("业务异常：{}", ex.getMessage());
        return Result.fail(ex.getCodeEnum());
    }

    /**
     * 捕获其余所有异常
     */
    @ExceptionHandler(Exception.class)
    public Result<?> allExceptionHandler(Exception ex){
        log.error("系统异常", ex);
        return Result.fail(ResultCode.SUCCESS); // 这里你按需换兜底枚举
    }
}
