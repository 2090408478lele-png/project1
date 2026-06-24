package com.example.shortvideo.service.impl;

import com.example.shortvideo.context.UserContext;
import com.example.shortvideo.dto.CommentRequest;
import com.example.shortvideo.entity.Comment;
import com.example.shortvideo.mapper.CommentMapper;
import com.example.shortvideo.mapper.InteractionMapper;
import com.example.shortvideo.mapper.VideoMapper;
import com.example.shortvideo.service.InteractionService;
import com.example.shortvideo.vo.CommentVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InteractionServiceImpl implements InteractionService {

    private final InteractionMapper interactionMapper;
    private final VideoMapper videoMapper;
    private final CommentMapper commentMapper;

    @Override
    public void toggleLike(Long videoId) {
        Long userId = UserContext.getUserId();
        if (interactionMapper.existLike(videoId, userId) != null) {
            interactionMapper.deleteLike(videoId, userId);
            videoMapper.updateLikeCount(videoId, -1);
            return;
        }
        interactionMapper.insertLike(videoId, userId);
        videoMapper.updateLikeCount(videoId, 1);
    }

    @Override
    public void toggleFavorite(Long videoId) {
        Long userId = UserContext.getUserId();
        if (interactionMapper.existFavorite(videoId, userId) != null) {
            interactionMapper.deleteFavorite(videoId, userId);
            videoMapper.updateFavoriteCount(videoId, -1);
            return;
        }
        interactionMapper.insertFavorite(videoId, userId);
        videoMapper.updateFavoriteCount(videoId, 1);
    }

    @Override
    public void toggleFollow(Long followUserId) {
        Long userId = UserContext.getUserId();
        if (userId.equals(followUserId)) {
            return;
        }
        if (interactionMapper.existFollow(userId, followUserId) != null) {
            interactionMapper.deleteFollow(userId, followUserId);
            return;
        }
        interactionMapper.insertFollow(userId, followUserId);
    }

    @Override
    public void comment(CommentRequest request) {
        Comment comment = new Comment();
        comment.setVideoId(request.getVideoId());
        comment.setUserId(UserContext.getUserId());
        comment.setContent(request.getContent());
        comment.setDeleted(0);
        comment.setCreatedAt(LocalDateTime.now());
        commentMapper.insert(comment);
        videoMapper.updateCommentCount(request.getVideoId(), 1);
    }

    @Override
    public List<CommentVO> comments(Long videoId) {
        return commentMapper.selectByVideoId(videoId);
    }
}
