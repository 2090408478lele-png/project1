package com.example.shortvideo.mapper;

import com.example.shortvideo.entity.Category;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {
    List<Category> selectEnabledList();
    List<Category> selectAll();
    Category selectById(Long id);
    int insert(Category category);
    int update(Category category);
    int deleteById(Long id);
}
