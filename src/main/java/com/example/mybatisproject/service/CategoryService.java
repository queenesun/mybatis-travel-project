package com.example.mybatisproject.service;

import com.example.mybatisproject.dto.CategoryDto;
import com.example.mybatisproject.mapper.CategoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryMapper categoryMapper;

    // 전체 카테고리 목록 조회
    @Transactional(readOnly = true)
    public List<CategoryDto> getAllCategories() {
        return categoryMapper.findAll();
    }

    // 카테고리 상세 조회
    @Transactional(readOnly = true)
    public CategoryDto getCategory(Integer id) {
        return categoryMapper.findById(id);
    }

    // 카테고리 등록
    @Transactional
    public CategoryDto createCategory(CategoryDto category) {
        categoryMapper.insert(category);
        return category;  // ID가 채워져서 반환됨
    }

    // 카테고리 수정
    @Transactional
    public void updateCategory(CategoryDto category) {
        categoryMapper.update(category);
    }

    // 카테고리 삭제
    @Transactional
    public void deleteCategory(Integer id) {
        categoryMapper.delete(id);
    }
}