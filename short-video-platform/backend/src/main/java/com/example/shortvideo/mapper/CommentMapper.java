package com.example.shortvideo.mapper;

import com.example.shortvideo.entity.Comment;
import com.example.shortvideo.vo.CommentVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CommentMapper {
    int insert(Comment comment);
    Comment selectById(Long id);
    List<CommentVO> selectByVideoId(Long videoId);
    List<CommentVO> adminPage(@Param("keyword") String keyword, @Param("offset") Integer offset, @Param("size") Integer size);
    Long adminCount(@Param("keyword") String keyword);
    int softDelete(Long id);
    Long totalCount();
}
