package com.example.shortvideo.service.impl;

import com.example.shortvideo.common.PageResult;
import com.example.shortvideo.entity.Comment;
import com.example.shortvideo.mapper.CommentMapper;
import com.example.shortvideo.mapper.UserMapper;
import com.example.shortvideo.mapper.VideoMapper;
import com.example.shortvideo.service.AdminService;
import com.example.shortvideo.vo.CommentVO;
import com.example.shortvideo.vo.DashboardVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final UserMapper userMapper;
    private final VideoMapper videoMapper;
    private final CommentMapper commentMapper;

    @Override
    public DashboardVO dashboard() {
        return new DashboardVO(
                userMapper.adminCount(null),
                videoMapper.adminCount(null, null),
                videoMapper.countPendingVideos(),
                commentMapper.totalCount()
        );
    }

    @Override
    public PageResult<CommentVO> commentPage(String keyword, Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        return new PageResult<>(commentMapper.adminCount(keyword), commentMapper.adminPage(keyword, offset, pageSize));
    }

    @Override
    public void deleteComment(Long commentId) {
        Comment comment = commentMapper.selectById(commentId);
        if (comment != null && comment.getDeleted().equals(0)) {
            commentMapper.softDelete(commentId);
            videoMapper.updateCommentCount(comment.getVideoId(), -1);
        }
    }
}
