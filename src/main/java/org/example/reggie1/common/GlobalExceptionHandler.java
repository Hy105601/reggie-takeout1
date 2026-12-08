package org.example.reggie1.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@ControllerAdvice(annotations = {Controller.class, org.springframework.web.bind.annotation.RestController.class})
@ResponseBody
public class GlobalExceptionHandler {

    /**
     * 捕获自定义业务异常（携带code，适配本次200/400/4001）
     */
    @ExceptionHandler(CustomException.class)
    public R<String> customExceptionHandler(CustomException ex){
        log.error("业务异常 code:{}, msg:{}", ex.getCode(), ex.getMessage());
        // 如果你的R类有 R.error(code,msg) 方法，就用下面这句
        return R.error(ex.getCode(), ex.getMessage());
    }

    /**
     * 捕获其余所有异常
     */
    @ExceptionHandler(Exception.class)
    public R<String> otherExceptionHandler(Exception ex){
        log.error("系统异常",ex);
        // 系统异常可以固定给500
        return R.error(500,"系统繁忙，请稍后重试");
    }
}
