package org.example.reggie1.common;

import org.example.reggie1.Result.ResultCode;

/**
 * 自定义业务异常
 */
public class CustomException extends RuntimeException{

    private ResultCode codeEnum;

    public CustomException(ResultCode codeEnum){
        super(codeEnum.getMsg());
        this.codeEnum = codeEnum;
    }

    public ResultCode getCodeEnum() {
        return codeEnum;
    }
}
