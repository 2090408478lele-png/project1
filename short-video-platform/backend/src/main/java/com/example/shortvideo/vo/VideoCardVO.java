package com.example.shortvideo.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class VideoCardVO {
    private Long id;
    private String title;
    private String description;
    private String tags;
    private String videoUrl;
    private String coverUrl;
    private Long categoryId;
    private String categoryName;
    private Long userId;
    private String authorName;
    private String authorAvatar;
    private Long playCount;
    private Long likeCount;
    private Long favoriteCount;
    private Long commentCount;
    private Integer auditStatus;
    private String auditRemark;
    private LocalDateTime createdAt;
}
