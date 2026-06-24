package com.example.shortvideo.service.impl;

import com.example.shortvideo.common.PageResult;
import com.example.shortvideo.context.UserContext;
import com.example.shortvideo.dto.VideoPublishRequest;
import com.example.shortvideo.entity.Video;
import com.example.shortvideo.exception.BusinessException;
import com.example.shortvideo.mapper.VideoMapper;
import com.example.shortvideo.service.VideoService;
import com.example.shortvideo.vo.VideoCardVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VideoServiceImpl implements VideoService {

    private final VideoMapper videoMapper;

    @Override
    public void publish(VideoPublishRequest request) {
        Video video = new Video();
        video.setTitle(request.getTitle());
        video.setDescription(request.getDescription());
        video.setCategoryId(request.getCategoryId());
        video.setTags(request.getTags());
        video.setVideoUrl(request.getVideoUrl());
        video.setCoverUrl(request.getCoverUrl());
        video.setUserId(UserContext.getUserId());
        video.setAuditStatus(0);
        video.setAuditRemark("待审核");
        video.setPlayCount(0L);
        video.setLikeCount(0L);
        video.setFavoriteCount(0L);
        video.setCommentCount(0L);
        video.setDeleted(0);
        video.setCreatedAt(LocalDateTime.now());
        video.setUpdatedAt(LocalDateTime.now());
        videoMapper.insert(video);
    }

    @Override
    public PageResult<VideoCardVO> pagePublicVideos(String keyword, Long categoryId, Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        return new PageResult<>(videoMapper.countPublicVideos(keyword, categoryId),
                videoMapper.selectPublicVideos(keyword, categoryId, offset, pageSize));
    }

    @Override
    public VideoCardVO getDetail(Long videoId) {
        VideoCardVO detail = videoMapper.selectVideoDetail(videoId);
        if (detail == null) {
            throw new BusinessException("视频不存在");
        }
        return detail;
    }

    @Override
    public List<VideoCardVO> hotVideos() {
        return videoMapper.selectHotVideos(6);
    }

    @Override
    public List<VideoCardVO> myWorks(Long userId) {
        return videoMapper.selectUserWorks(userId);
    }

    @Override
    public List<VideoCardVO> myFavorites(Long userId) {
        return videoMapper.selectFavoriteVideos(userId);
    }

    @Override
    public void addPlayCount(Long videoId) {
        videoMapper.incrementPlayCount(videoId);
    }

    @Override
    public PageResult<VideoCardVO> pendingPage(Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        return new PageResult<>(videoMapper.countPendingVideos(), videoMapper.selectPendingVideos(offset, pageSize));
    }

    @Override
    public PageResult<VideoCardVO> adminPage(String keyword, Integer auditStatus, Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        return new PageResult<>(videoMapper.adminCount(keyword, auditStatus),
                videoMapper.adminPage(keyword, auditStatus, offset, pageSize));
    }

    @Override
    public void deleteVideo(Long videoId) {
        if (videoMapper.softDelete(videoId) <= 0) {
            throw new BusinessException("删除失败");
        }
    }
}
