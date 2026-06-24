package com.example.shortvideo.controller;

import com.example.shortvideo.common.ApiResponse;
import com.example.shortvideo.dto.LoginRequest;
import com.example.shortvideo.dto.RegisterRequest;
import com.example.shortvideo.service.AuthService;
import com.example.shortvideo.vo.LoginResponseVO;
import com.example.shortvideo.vo.LoginUserVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ApiResponse<LoginResponseVO> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.success(authService.login(request));
    }

    @PostMapping("/register")
    public ApiResponse<Void> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        return ApiResponse.success();
    }

    @GetMapping("/me")
    public ApiResponse<LoginUserVO> me() {
        return ApiResponse.success(authService.currentUser());
    }
}
