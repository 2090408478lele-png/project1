package com.example.shortvideo.service;

import com.example.shortvideo.common.PageResult;
import com.example.shortvideo.dto.AuditRequest;
import com.example.shortvideo.entity.AuditRecord;

public interface AuditService {
    void audit(AuditRequest request);
    PageResult<AuditRecord> page(Integer pageNum, Integer pageSize);
}
