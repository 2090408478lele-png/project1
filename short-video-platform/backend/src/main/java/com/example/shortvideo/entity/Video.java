package com.example.shortvideo.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Video {
    private Long id;
    private String title;
    private String description;
    private Long categoryId;
    private String tags;
    private String videoUrl;
    private String coverUrl;
    private Long userId;
    private Integer auditStatus;
    private String auditRemark;
    private Long playCount;
    private Long likeCount;
    private Long favoriteCount;
    private Long commentCount;
    private Integer deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
