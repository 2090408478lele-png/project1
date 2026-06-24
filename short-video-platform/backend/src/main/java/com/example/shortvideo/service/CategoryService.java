package com.example.shortvideo.service;

import com.example.shortvideo.dto.CategoryRequest;
import com.example.shortvideo.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> enabledList();
    List<Category> adminList();
    void save(CategoryRequest request);
    void delete(Long id);
}
