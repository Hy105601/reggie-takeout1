package com.shiguang.takeout.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.shiguang.takeout.common.BaseContext;
import com.shiguang.takeout.common.JwtUtil;
import com.shiguang.takeout.common.Result;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.nio.charset.StandardCharsets;

/**
 * 管理端登录拦截器
 *
 * 每个 /admin/** 请求进来，先在这里过一遍：
 *   1. 取出令牌（兼容两种写法：header 里的 token，或 Authorization: Bearer xxx）
 *   2. 用【管理端密钥】验签
 *   3. 验不过 / token为空 → 直接写回 401，请求到此为止，Controller 根本不会被执行
 *   4. 验过了 → 把 id 写进 ThreadLocal，放行
 *   5. 请求结束 → 清理 ThreadLocal
 */
@Component
@RequiredArgsConstructor
public class AdminTokenInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;
    private final ObjectMapper objectMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 浏览器跨域 OPTIONS 预检请求，不带令牌，直接放行
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 兼容两种传令牌方式
        String token = request.getHeader("token");
        if (token == null || token.isBlank()) {
            token = request.getHeader("Authorization");
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7);
            }
        }

        // token 还是空，直接返回未登录
        if (token == null || token.isBlank()) {
            writeUnauthorized(response);
            return false;
        }

        // 管理端专用解析方法，用户端token在这里解析失败
        Claims claims = jwtUtil.parseAdminToken(token);
        if (claims == null) {
            writeUnauthorized(response);
            return false;
        }

        // 存入当前登录人ID到上下文
        BaseContext.setCurrentId(((Number) claims.get("id")).longValue());
        return true;
    }

    /**
     * 请求完成后清理ThreadLocal，防止线程复用串数据
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        BaseContext.clear();
    }

    /**
     * 返回未登录响应
     * HTTP状态码200，业务code=401，方便前端统一处理
     */
    private void writeUnauthorized(HttpServletResponse response) throws Exception {
        response.setStatus(200);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getWriter().write(objectMapper.writeValueAsString(Result.error(401, "登录已失效，请重新登录")));
    }
}
