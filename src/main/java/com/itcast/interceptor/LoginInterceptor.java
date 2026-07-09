package com.itcast.interceptor;

import com.itcast.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 从请求头中获取token
        String token = request.getHeader("token");

        // 2. 判断token是否为空
        if (token == null || token.isEmpty()) {
            // 未携带token，设置状态码401
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        try {
            // 3. 解析token，如果解析失败会抛出异常
            Claims claims = JwtUtils.parseToken(token);
            // 解析成功，放行请求
            return true;
        } catch (Exception e) {
            // token无效/过期，设置状态码401
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
    }
}