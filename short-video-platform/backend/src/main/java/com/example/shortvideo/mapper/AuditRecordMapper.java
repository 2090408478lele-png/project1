package com.example.shortvideo.mapper;

import com.example.shortvideo.entity.AuditRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AuditRecordMapper {
    int insert(AuditRecord auditRecord);
    List<AuditRecord> page(@Param("offset") Integer offset, @Param("size") Integer size);
    Long count();
}
