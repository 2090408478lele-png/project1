package com.example.shortvideo.service;

import com.example.shortvideo.common.PageResult;
import com.example.shortvideo.vo.CommentVO;
import com.example.shortvideo.vo.DashboardVO;

public interface AdminService {
    DashboardVO dashboard();
    PageResult<CommentVO> commentPage(String keyword, Integer pageNum, Integer pageSize);
    void deleteComment(Long commentId);
}
