package org.example.reggie1.utils;

import java.util.Random;

/**
 * 生成手机验证码工具
 */
public class ValidateCodeUtils {

    /**
     * 生成数字验证码字符串，支持前导0
     * @param length 验证码长度 4位 /6位
     * @return 验证码字符串，例如 001234
     */
    public static String generateValidateCode(int length){
        Random random = new Random();
        int bound;
        if(length == 4){
            bound = 10000;
        }else if(length == 6){
            bound = 1000000;
        }else {
            throw new RuntimeException("只支持4位或6位验证码");
        }
        // %0nd 自动补前导0
        return String.format("%0" + length + "d", random.nextInt(bound));
    }

}
