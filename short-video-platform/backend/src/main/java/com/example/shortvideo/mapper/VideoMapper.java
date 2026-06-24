package com.example.shortvideo.mapper;

import com.example.shortvideo.entity.Video;
import com.example.shortvideo.vo.VideoCardVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface VideoMapper {
    int insert(Video video);
    Video selectById(Long id);
    int updateAuditResult(Video video);
    int incrementPlayCount(Long videoId);
    int updateLikeCount(@Param("videoId") Long videoId, @Param("delta") Integer delta);
    int updateFavoriteCount(@Param("videoId") Long videoId, @Param("delta") Integer delta);
    int updateCommentCount(@Param("videoId") Long videoId, @Param("delta") Integer delta);
    int softDelete(Long videoId);
    List<VideoCardVO> selectPublicVideos(@Param("keyword") String keyword, @Param("categoryId") Long categoryId, @Param("offset") Integer offset, @Param("size") Integer size);
    Long countPublicVideos(@Param("keyword") String keyword, @Param("categoryId") Long categoryId);
    VideoCardVO selectVideoDetail(@Param("videoId") Long videoId);
    List<VideoCardVO> selectHotVideos(@Param("limit") Integer limit);
    List<VideoCardVO> selectUserWorks(@Param("userId") Long userId);
    List<VideoCardVO> selectFavoriteVideos(@Param("userId") Long userId);
    List<VideoCardVO> selectPendingVideos(@Param("offset") Integer offset, @Param("size") Integer size);
    Long countPendingVideos();
    List<VideoCardVO> adminPage(@Param("keyword") String keyword, @Param("auditStatus") Integer auditStatus, @Param("offset") Integer offset, @Param("size") Integer size);
    Long adminCount(@Param("keyword") String keyword, @Param("auditStatus") Integer auditStatus);
}
