package com.example.shortvideo.interceptor;

import com.example.shortvideo.annotation.RequireRole;
import com.example.shortvideo.context.UserContext;
import com.example.shortvideo.entity.User;
import com.example.shortvideo.exception.BusinessException;
import com.example.shortvideo.mapper.UserMapper;
import com.example.shortvideo.utils.JwtUtil;
import com.example.shortvideo.vo.LoginUserVO;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;
    private final UserMapper userMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return true;
        }
        String uri = request.getRequestURI();
        if (uri.startsWith("/api/public") || "/api/auth/login".equals(uri) || "/api/auth/register".equals(uri)) {
            return true;
        }
        String token = request.getHeader("Authorization");
        if (token == null || token.isBlank()) {
            throw new BusinessException("请先登录");
        }
        token = token.replace("Bearer ", "");
        Claims claims = jwtUtil.parseToken(token);
        Long userId = Long.valueOf(claims.getSubject());
        User user = userMapper.selectById(userId);
        if (user == null || !user.getStatus().equals(1)) {
            throw new BusinessException("账号不可用");
        }
        List<String> roles = userMapper.selectRoleCodesByUserId(userId);
        LoginUserVO loginUser = LoginUserVO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .nickname(user.getNickname())
                .avatar(user.getAvatar())
                .roles(roles)
                .build();
        UserContext.set(loginUser);
        RequireRole requireRole = handlerMethod.getMethodAnnotation(RequireRole.class);
        if (requireRole == null) {
            requireRole = handlerMethod.getBeanType().getAnnotation(RequireRole.class);
        }
        if (requireRole != null) {
            boolean matched = Arrays.stream(requireRole.value()).anyMatch(roles::contains);
            if (!matched) {
                throw new BusinessException("无权限访问");
            }
        }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        UserContext.clear();
    }
}
