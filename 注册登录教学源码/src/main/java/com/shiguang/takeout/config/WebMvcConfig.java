package com.shiguang.takeout.config;

import com.shiguang.takeout.interceptor.AdminTokenInterceptor;
import com.shiguang.takeout.interceptor.UserTokenInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web 层配置：注册拦截器、注册密码加密器、允许跨域、静态资源映射
 */
@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

    private final AdminTokenInterceptor adminTokenInterceptor;
    private final UserTokenInterceptor userTokenInterceptor;

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 管理端：除了登录接口，全部需要令牌
        registry.addInterceptor(adminTokenInterceptor)
                .addPathPatterns("/admin/**")
                .excludePathPatterns("/admin/login");

        // 用户端：登录、发验证码是公开接口
        registry.addInterceptor(userTokenInterceptor)
                .addPathPatterns("/user/**")
                .excludePathPatterns(
                        "/user/login",
                        "/user/sendCode"
                );
    }

    /**
     * 静态资源映射
     * /backend/**  👉 classpath:/backend/
     * /login/**    👉 classpath:/static/login/
     * /front/**    👉 classpath:/front/
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 后台管理页面
        registry.addResourceHandler("/backend/**")
                .addResourceLocations("classpath:/backend/");
        // 登录页面
        registry.addResourceHandler("/login/**")
                .addResourceLocations("classpath:/static/login/");
        // 用户端H5页面
        registry.addResourceHandler("/front/**")
                .addResourceLocations("classpath:/front/");
    }

    /** 允许前端跨域访问（开发阶段用，生产环境应改成具体域名） */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
