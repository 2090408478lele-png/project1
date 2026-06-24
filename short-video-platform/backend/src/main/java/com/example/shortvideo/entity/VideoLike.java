package com.example.shortvideo.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class VideoLike {
    private Long id;
    private Long videoId;
    private Long userId;
    private LocalDateTime createdAt;
}
