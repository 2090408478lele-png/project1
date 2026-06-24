package com.example.shortvideo.service.impl;

import com.example.shortvideo.dto.CategoryRequest;
import com.example.shortvideo.entity.Category;
import com.example.shortvideo.mapper.CategoryMapper;
import com.example.shortvideo.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryMapper categoryMapper;

    @Override
    public List<Category> enabledList() {
        return categoryMapper.selectEnabledList();
    }

    @Override
    public List<Category> adminList() {
        return categoryMapper.selectAll();
    }

    @Override
    public void save(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.getName());
        category.setSort(request.getSort() == null ? 0 : request.getSort());
        category.setStatus(request.getStatus() == null ? 1 : request.getStatus());
        category.setUpdatedAt(LocalDateTime.now());
        if (request.getId() == null) {
            category.setCreatedAt(LocalDateTime.now());
            categoryMapper.insert(category);
            return;
        }
        category.setId(request.getId());
        categoryMapper.update(category);
    }

    @Override
    public void delete(Long id) {
        categoryMapper.deleteById(id);
    }
}
