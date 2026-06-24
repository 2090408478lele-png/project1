package com.example.shortvideo.service.impl;

import com.example.shortvideo.context.UserContext;
import com.example.shortvideo.dto.LoginRequest;
import com.example.shortvideo.dto.RegisterRequest;
import com.example.shortvideo.entity.User;
import com.example.shortvideo.exception.BusinessException;
import com.example.shortvideo.mapper.UserMapper;
import com.example.shortvideo.service.AuthService;
import com.example.shortvideo.utils.JwtUtil;
import com.example.shortvideo.utils.PasswordUtil;
import com.example.shortvideo.vo.LoginResponseVO;
import com.example.shortvideo.vo.LoginUserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;

    @Override
    public LoginResponseVO login(LoginRequest request) {
        User user = userMapper.selectByUsername(request.getUsername());
        if (user == null || !PasswordUtil.sha256(request.getPassword()).equals(user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }
        if (!user.getStatus().equals(1)) {
            throw new BusinessException("账号已被禁用");
        }
        List<String> roles = userMapper.selectRoleCodesByUserId(user.getId());
        LoginUserVO userVO = LoginUserVO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .nickname(user.getNickname())
                .avatar(user.getAvatar())
                .roles(roles)
                .build();
        return LoginResponseVO.builder()
                .token(jwtUtil.createToken(user.getId(), user.getUsername()))
                .userInfo(userVO)
                .build();
    }

    @Override
    public void register(RegisterRequest request) {
        if (userMapper.selectByUsername(request.getUsername()) != null) {
            throw new BusinessException("用户名已存在");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(PasswordUtil.sha256(request.getPassword()));
        user.setNickname(request.getNickname());
        user.setStatus(1);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        userMapper.insert(user);
        userMapper.insertUserRole(user.getId(), 1L);
    }

    @Override
    public LoginUserVO currentUser() {
        return UserContext.get();
    }
}
