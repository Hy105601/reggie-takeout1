package org.example.reggie1.Result;

public enum ResultCode {
    SUCCESS(200, "成功"),
    USER_NAME_EMPTY(400, "用户名不存在"),
    PASSWORD_ERROR(4001, "密码错误");

    private Integer code;
    private String msg;

    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}

