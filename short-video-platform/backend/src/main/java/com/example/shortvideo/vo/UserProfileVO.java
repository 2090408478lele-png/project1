package com.example.shortvideo.vo;

import lombok.Data;

@Data
public class UserProfileVO {
    private Long id;
    private String username;
    private String nickname;
    private String avatar;
    private String signature;
    private Long followCount;
    private Long fanCount;
    private Long worksCount;
    private Boolean followed;
}
