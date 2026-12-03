package org.example.reggie1;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


public class TestPassword {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String pwdHash = encoder.encode("123456");
        System.out.println(pwdHash);
    }
}

