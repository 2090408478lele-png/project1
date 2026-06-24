package com.example.shortvideo.service;

import com.example.shortvideo.common.PageResult;
import com.example.shortvideo.dto.VideoPublishRequest;
import com.example.shortvideo.vo.VideoCardVO;

import java.util.List;

public interface VideoService {
    void publish(VideoPublishRequest request);
    PageResult<VideoCardVO> pagePublicVideos(String keyword, Long categoryId, Integer pageNum, Integer pageSize);
    VideoCardVO getDetail(Long videoId);
    List<VideoCardVO> hotVideos();
    List<VideoCardVO> myWorks(Long userId);
    List<VideoCardVO> myFavorites(Long userId);
    void addPlayCount(Long videoId);
    PageResult<VideoCardVO> pendingPage(Integer pageNum, Integer pageSize);
    PageResult<VideoCardVO> adminPage(String keyword, Integer auditStatus, Integer pageNum, Integer pageSize);
    void deleteVideo(Long videoId);
}
