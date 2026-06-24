package com.example.shortvideo.service;

import com.example.shortvideo.dto.CommentRequest;
import com.example.shortvideo.vo.CommentVO;

import java.util.List;

public interface InteractionService {
    void toggleLike(Long videoId);
    void toggleFavorite(Long videoId);
    void toggleFollow(Long followUserId);
    void comment(CommentRequest request);
    List<CommentVO> comments(Long videoId);
}
