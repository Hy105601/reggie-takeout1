package org.example.reggie1.Result;

public enum ResultCode {
    SUCCESS(200, "成功"),
    USER_NAME_EMPTY(4000, "用户名不存在"),
    PASSWORD_ERROR(4001, "密码错误"),
    ACCOUNT_DISABLE(4002, "该账号已被禁用"),
    CODE_ERROR(4003, "验证码不正确"),
    TOKEN_INVALID(4004, "令牌无效或已过期"),
    ACCOUNT_LOCKED(4005, "登录失败次数过多，账号已锁定");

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
