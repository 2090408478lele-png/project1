package com.example.shortvideo.controller;

import com.example.shortvideo.common.ApiResponse;
import com.example.shortvideo.context.UserContext;
import com.example.shortvideo.dto.ProfileUpdateRequest;
import com.example.shortvideo.dto.VideoPublishRequest;
import com.example.shortvideo.service.UserService;
import com.example.shortvideo.service.VideoService;
import com.example.shortvideo.vo.UserProfileVO;
import com.example.shortvideo.vo.VideoCardVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final VideoService videoService;

    @PutMapping("/profile")
    public ApiResponse<Void> updateProfile(@Valid @RequestBody ProfileUpdateRequest request) {
        userService.updateProfile(request);
        return ApiResponse.success();
    }

    @GetMapping("/profile/{userId}")
    public ApiResponse<UserProfileVO> profile(@PathVariable Long userId) {
        return ApiResponse.success(userService.profile(userId));
    }

    @PostMapping("/videos")
    public ApiResponse<Void> publish(@Valid @RequestBody VideoPublishRequest request) {
        videoService.publish(request);
        return ApiResponse.success();
    }

    @GetMapping("/videos/mine")
    public ApiResponse<List<VideoCardVO>> mine() {
        return ApiResponse.success(videoService.myWorks(UserContext.getUserId()));
    }

    @GetMapping("/videos/favorites")
    public ApiResponse<List<VideoCardVO>> favorites() {
        return ApiResponse.success(videoService.myFavorites(UserContext.getUserId()));
    }

    @GetMapping("/follows")
    public ApiResponse<List<UserProfileVO>> follows() {
        return ApiResponse.success(userService.followList(UserContext.getUserId()));
    }
}
