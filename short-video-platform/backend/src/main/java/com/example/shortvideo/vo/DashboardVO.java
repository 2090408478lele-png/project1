package com.example.shortvideo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardVO {
    private Long userCount;
    private Long videoCount;
    private Long pendingCount;
    private Long commentCount;
}
