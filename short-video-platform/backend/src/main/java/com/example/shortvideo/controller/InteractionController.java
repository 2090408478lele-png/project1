package com.example.shortvideo.controller;

import com.example.shortvideo.common.ApiResponse;
import com.example.shortvideo.dto.CommentRequest;
import com.example.shortvideo.service.InteractionService;
import com.example.shortvideo.service.VideoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/interactions")
@RequiredArgsConstructor
public class InteractionController {

    private final InteractionService interactionService;
    private final VideoService videoService;

    @PostMapping("/like/{videoId}")
    public ApiResponse<Void> toggleLike(@PathVariable Long videoId) {
        interactionService.toggleLike(videoId);
        return ApiResponse.success();
    }

    @PostMapping("/favorite/{videoId}")
    public ApiResponse<Void> toggleFavorite(@PathVariable Long videoId) {
        interactionService.toggleFavorite(videoId);
        return ApiResponse.success();
    }

    @PostMapping("/follow/{followUserId}")
    public ApiResponse<Void> toggleFollow(@PathVariable Long followUserId) {
        interactionService.toggleFollow(followUserId);
        return ApiResponse.success();
    }

    @PostMapping("/comment")
    public ApiResponse<Void> comment(@Valid @RequestBody CommentRequest request) {
        interactionService.comment(request);
        return ApiResponse.success();
    }

    @PostMapping("/play/{videoId}")
    public ApiResponse<Void> play(@PathVariable Long videoId) {
        videoService.addPlayCount(videoId);
        return ApiResponse.success();
    }
}
