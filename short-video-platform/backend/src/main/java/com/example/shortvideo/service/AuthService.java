package com.example.shortvideo.service;

import com.example.shortvideo.dto.LoginRequest;
import com.example.shortvideo.dto.RegisterRequest;
import com.example.shortvideo.vo.LoginResponseVO;
import com.example.shortvideo.vo.LoginUserVO;

public interface AuthService {
    LoginResponseVO login(LoginRequest request);
    void register(RegisterRequest request);
    LoginUserVO currentUser();
}
