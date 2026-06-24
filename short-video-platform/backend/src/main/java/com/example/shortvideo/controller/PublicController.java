package com.example.shortvideo.controller;

import com.example.shortvideo.common.ApiResponse;
import com.example.shortvideo.common.PageResult;
import com.example.shortvideo.entity.Category;
import com.example.shortvideo.service.CategoryService;
import com.example.shortvideo.service.InteractionService;
import com.example.shortvideo.service.VideoService;
import com.example.shortvideo.vo.CommentVO;
import com.example.shortvideo.vo.VideoCardVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
public class PublicController {

    private final VideoService videoService;
    private final CategoryService categoryService;
    private final InteractionService interactionService;

    @GetMapping("/videos")
    public ApiResponse<PageResult<VideoCardVO>> videos(@RequestParam(required = false) String keyword,
                                                       @RequestParam(required = false) Long categoryId,
                                                       @RequestParam(defaultValue = "1") Integer pageNum,
                                                       @RequestParam(defaultValue = "12") Integer pageSize) {
        return ApiResponse.success(videoService.pagePublicVideos(keyword, categoryId, pageNum, pageSize));
    }

    @GetMapping("/videos/{id}")
    public ApiResponse<VideoCardVO> detail(@PathVariable Long id) {
        return ApiResponse.success(videoService.getDetail(id));
    }

    @GetMapping("/videos/{id}/comments")
    public ApiResponse<List<CommentVO>> comments(@PathVariable Long id) {
        return ApiResponse.success(interactionService.comments(id));
    }

    @GetMapping("/videos/hot")
    public ApiResponse<List<VideoCardVO>> hot() {
        return ApiResponse.success(videoService.hotVideos());
    }

    @GetMapping("/categories")
    public ApiResponse<List<Category>> categories() {
        return ApiResponse.success(categoryService.enabledList());
    }
}
