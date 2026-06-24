package com.example.shortvideo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserStatusRequest {
    @NotNull
    private Long userId;
    @NotNull
    private Integer status;
}
