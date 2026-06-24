package com.example.shortvideo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProfileUpdateRequest {
    @NotBlank
    private String nickname;
    private String signature;
    private String avatar;
}
