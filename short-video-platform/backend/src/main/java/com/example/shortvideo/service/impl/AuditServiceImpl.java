package com.example.shortvideo.service.impl;

import com.example.shortvideo.common.PageResult;
import com.example.shortvideo.context.UserContext;
import com.example.shortvideo.dto.AuditRequest;
import com.example.shortvideo.entity.AuditRecord;
import com.example.shortvideo.entity.Video;
import com.example.shortvideo.exception.BusinessException;
import com.example.shortvideo.mapper.AuditRecordMapper;
import com.example.shortvideo.mapper.VideoMapper;
import com.example.shortvideo.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final VideoMapper videoMapper;
    private final AuditRecordMapper auditRecordMapper;

    @Override
    public void audit(AuditRequest request) {
        Video source = videoMapper.selectById(request.getVideoId());
        if (source == null) {
            throw new BusinessException("视频不存在");
        }
        if (request.getAuditStatus().equals(2) && (request.getAuditRemark() == null || request.getAuditRemark().isBlank())) {
            throw new BusinessException("驳回视频时必须填写审核意见");
        }
        Video video = new Video();
        video.setId(request.getVideoId());
        video.setAuditStatus(request.getAuditStatus());
        video.setAuditRemark(request.getAuditStatus() == 1 ? "审核通过" : request.getAuditRemark());
        video.setUpdatedAt(LocalDateTime.now());
        videoMapper.updateAuditResult(video);

        AuditRecord record = new AuditRecord();
        record.setVideoId(request.getVideoId());
        record.setReviewerId(UserContext.getUserId());
        record.setAuditStatus(request.getAuditStatus());
        record.setAuditRemark(video.getAuditRemark());
        record.setCreatedAt(LocalDateTime.now());
        auditRecordMapper.insert(record);
    }

    @Override
    public PageResult<AuditRecord> page(Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        return new PageResult<>(auditRecordMapper.count(), auditRecordMapper.page(offset, pageSize));
    }
}
