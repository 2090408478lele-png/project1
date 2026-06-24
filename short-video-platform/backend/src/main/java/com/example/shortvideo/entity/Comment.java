package com.example.shortvideo.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Comment {
    private Long id;
    private Long videoId;
    private Long userId;
    private String content;
    private Integer deleted;
    private LocalDateTime createdAt;
}
