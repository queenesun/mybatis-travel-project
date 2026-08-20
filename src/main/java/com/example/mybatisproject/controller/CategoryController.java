package com.example.mybatisproject.controller;

import com.example.mybatisproject.dto.CategoryDto;
import com.example.mybatisproject.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    // 전체 카테고리 목록 조회
    @GetMapping
    public List<CategoryDto> getAllCategories() {
        return categoryService.getAllCategories();
    }

    // 카테고리 상세 조회
    @GetMapping("/{id}")
    public CategoryDto getCategory(@PathVariable Integer id) {
        return categoryService.getCategory(id);
    }

    // 카테고리 등록
    @PostMapping
    public CategoryDto createCategory(@RequestBody CategoryDto category) {
        return categoryService.createCategory(category);
    }

    // 카테고리 수정
    @PutMapping("/{id}")
    public void updateCategory(@PathVariable Integer id, @RequestBody CategoryDto category) {
        category.setId(id);
        categoryService.updateCategory(category);
    }

    // 카테고리 삭제
    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Integer id) {
        categoryService.deleteCategory(id);
    }
}