package com.shiguang.takeout.controller;

import com.shiguang.takeout.common.BaseContext;
import com.shiguang.takeout.common.Result;
import com.shiguang.takeout.dto.UserLoginDTO;
import com.shiguang.takeout.entity.User;
import com.shiguang.takeout.service.UserAuthService;
import com.shiguang.takeout.vo.UserLoginVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * 用户端认证接口（手机号 + 验证码，首次登录自动注册）
 */
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserAuthController {

    private final UserAuthService userAuthService;

    // 验证码缓存
    private final Map<String, String> codeMap = new HashMap<>();

    /**
     * 发送验证码
     * 生成6位随机验证码，控制台打印，返回不携带验证码
     */
    @PostMapping("/sendCode")
    public Result sendCode(@RequestParam String phone) {
        String code = String.format("%06d", new Random().nextInt(1000000));
        System.out.println("手机号：" + phone + "，验证码：" + code);
        codeMap.put(phone, code);
        return Result.success("验证码已发送，请查看控制台");
    }

    /**
     * 登录
     * 验证码校验放在controller，不修改service接口
     */
    @PostMapping("/login")
    public Result<UserLoginVO> login(@RequestBody @Valid UserLoginDTO dto) {
        // controller这里校验验证码
        String correctCode = codeMap.get(dto.getPhone());
        if (correctCode == null || !correctCode.equals(dto.getCode())) {
            return Result.error("验证码错误");
        }
        // 直接调用原来的login方法，接口不动！
        UserLoginVO vo = userAuthService.login(dto);
        return Result.success(vo.getIsNewUser() ? "欢迎新用户，已自动注册" : "登录成功", vo);
    }

    /**
     * 查询当前用户信息
     */
    @GetMapping("/info")
    public Result<User> info() {
        return Result.success(userAuthService.getById(BaseContext.getCurrentId()));
    }
}
