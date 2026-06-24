package com.example.shortvideo.controller;

import com.example.shortvideo.annotation.RequireRole;
import com.example.shortvideo.common.ApiResponse;
import com.example.shortvideo.common.PageResult;
import com.example.shortvideo.dto.AuditRequest;
import com.example.shortvideo.entity.AuditRecord;
import com.example.shortvideo.service.AuditService;
import com.example.shortvideo.service.VideoService;
import com.example.shortvideo.vo.VideoCardVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/review")
@RequireRole({"REVIEWER", "ADMIN"})
@RequiredArgsConstructor
public class ReviewController {

    private final VideoService videoService;
    private final AuditService auditService;

    @GetMapping("/pending")
    public ApiResponse<PageResult<VideoCardVO>> pending(@RequestParam(defaultValue = "1") Integer pageNum,
                                                        @RequestParam(defaultValue = "10") Integer pageSize) {
        return ApiResponse.success(videoService.pendingPage(pageNum, pageSize));
    }

    @PostMapping("/audit")
    public ApiResponse<Void> audit(@Valid @RequestBody AuditRequest request) {
        auditService.audit(request);
        return ApiResponse.success();
    }

    @GetMapping("/records")
    public ApiResponse<PageResult<AuditRecord>> records(@RequestParam(defaultValue = "1") Integer pageNum,
                                                        @RequestParam(defaultValue = "10") Integer pageSize) {
        return ApiResponse.success(auditService.page(pageNum, pageSize));
    }
}
