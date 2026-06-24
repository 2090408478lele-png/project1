package com.example.shortvideo.controller;

import com.example.shortvideo.common.ApiResponse;
import com.example.shortvideo.config.AppProperties;
import com.example.shortvideo.utils.FileUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/upload")
@RequiredArgsConstructor
public class UploadController {

    private final FileUtil fileUtil;
    private final AppProperties appProperties;

    @PostMapping("/video")
    public ApiResponse<Map<String, String>> uploadVideo(@RequestParam("file") MultipartFile file) {
        String path = fileUtil.save(file, appProperties.getUploadDir(), "video",
                List.of("video/mp4", "video/webm", "video/ogg"), 300L * 1024 * 1024);
        return ApiResponse.success(Map.of("url", path));
    }

    @PostMapping("/cover")
    public ApiResponse<Map<String, String>> uploadCover(@RequestParam("file") MultipartFile file) {
        String path = fileUtil.save(file, appProperties.getUploadDir(), "cover",
                List.of("image/jpeg", "image/png", "image/webp"), 10L * 1024 * 1024);
        return ApiResponse.success(Map.of("url", path));
    }

    @PostMapping("/avatar")
    public ApiResponse<Map<String, String>> uploadAvatar(@RequestParam("file") MultipartFile file) {
        String path = fileUtil.save(file, appProperties.getUploadDir(), "avatar",
                List.of("image/jpeg", "image/png", "image/webp"), 5L * 1024 * 1024);
        return ApiResponse.success(Map.of("url", path));
    }
}
