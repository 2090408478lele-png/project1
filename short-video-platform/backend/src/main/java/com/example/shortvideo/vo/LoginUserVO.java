package com.example.shortvideo.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginUserVO {
    private Long id;
    private String username;
    private String nickname;
    private String avatar;
    private List<String> roles;
}
