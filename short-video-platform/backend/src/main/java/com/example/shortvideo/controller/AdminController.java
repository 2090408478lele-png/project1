package com.example.shortvideo.controller;

import com.example.shortvideo.annotation.RequireRole;
import com.example.shortvideo.common.ApiResponse;
import com.example.shortvideo.common.PageResult;
import com.example.shortvideo.dto.CategoryRequest;
import com.example.shortvideo.dto.UserStatusRequest;
import com.example.shortvideo.entity.Category;
import com.example.shortvideo.entity.User;
import com.example.shortvideo.service.AdminService;
import com.example.shortvideo.service.CategoryService;
import com.example.shortvideo.service.UserService;
import com.example.shortvideo.service.VideoService;
import com.example.shortvideo.vo.CommentVO;
import com.example.shortvideo.vo.DashboardVO;
import com.example.shortvideo.vo.VideoCardVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequireRole("ADMIN")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;
    private final UserService userService;
    private final VideoService videoService;
    private final CategoryService categoryService;

    @GetMapping("/dashboard")
    public ApiResponse<DashboardVO> dashboard() {
        return ApiResponse.success(adminService.dashboard());
    }

    @GetMapping("/users")
    public ApiResponse<PageResult<User>> users(@RequestParam(required = false) String keyword,
                                               @RequestParam(defaultValue = "1") Integer pageNum,
                                               @RequestParam(defaultValue = "10") Integer pageSize) {
        return ApiResponse.success(userService.adminPage(keyword, pageNum, pageSize));
    }

    @PutMapping("/users/status")
    public ApiResponse<Void> userStatus(@Valid @RequestBody UserStatusRequest request) {
        userService.updateStatus(request.getUserId(), request.getStatus());
        return ApiResponse.success();
    }

    @GetMapping("/videos")
    public ApiResponse<PageResult<VideoCardVO>> videos(@RequestParam(required = false) String keyword,
                                                       @RequestParam(required = false) Integer auditStatus,
                                                       @RequestParam(defaultValue = "1") Integer pageNum,
                                                       @RequestParam(defaultValue = "10") Integer pageSize) {
        return ApiResponse.success(videoService.adminPage(keyword, auditStatus, pageNum, pageSize));
    }

    @DeleteMapping("/videos/{videoId}")
    public ApiResponse<Void> deleteVideo(@PathVariable Long videoId) {
        videoService.deleteVideo(videoId);
        return ApiResponse.success();
    }

    @GetMapping("/categories")
    public ApiResponse<List<Category>> categories() {
        return ApiResponse.success(categoryService.adminList());
    }

    @PostMapping("/categories")
    public ApiResponse<Void> saveCategory(@Valid @RequestBody CategoryRequest request) {
        categoryService.save(request);
        return ApiResponse.success();
    }

    @DeleteMapping("/categories/{id}")
    public ApiResponse<Void> deleteCategory(@PathVariable Long id) {
        categoryService.delete(id);
        return ApiResponse.success();
    }

    @GetMapping("/comments")
    public ApiResponse<PageResult<CommentVO>> comments(@RequestParam(required = false) String keyword,
                                                       @RequestParam(defaultValue = "1") Integer pageNum,
                                                       @RequestParam(defaultValue = "10") Integer pageSize) {
        return ApiResponse.success(adminService.commentPage(keyword, pageNum, pageSize));
    }

    @DeleteMapping("/comments/{commentId}")
    public ApiResponse<Void> deleteComment(@PathVariable Long commentId) {
        adminService.deleteComment(commentId);
        return ApiResponse.success();
    }
}
