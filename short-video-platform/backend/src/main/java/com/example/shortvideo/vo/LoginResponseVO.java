package com.example.shortvideo.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class LoginResponseVO {
    private String token;
    private LoginUserVO userInfo;
}
