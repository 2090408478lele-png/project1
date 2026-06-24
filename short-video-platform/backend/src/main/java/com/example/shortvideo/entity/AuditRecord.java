package com.example.shortvideo.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AuditRecord {
    private Long id;
    private Long videoId;
    private Long reviewerId;
    private Integer auditStatus;
    private String auditRemark;
    private LocalDateTime createdAt;
}
