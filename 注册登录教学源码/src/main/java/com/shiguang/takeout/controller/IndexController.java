package com.shiguang.takeout.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {
    // 访问根路径，跳转到管理端首页
    @GetMapping("/")
    public String index() {
        return "redirect:/backend/index.html";
    }
}
