package com.example.shortvideo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AuditRequest {
    @NotNull
    private Long videoId;
    @NotNull
    private Integer auditStatus;
    private String auditRemark;
}
