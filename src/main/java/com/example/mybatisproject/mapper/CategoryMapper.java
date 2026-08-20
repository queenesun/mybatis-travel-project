package com.example.mybatisproject.mapper;

import com.example.mybatisproject.dto.CategoryDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CategoryMapper {
    
    // 전체 카테고리 목록 조회
    List<CategoryDto> findAll();
    
    // 카테고리 상세 조회
    CategoryDto findById(@Param("id") Integer id);
    
    // 카테고리 등록
    void insert(CategoryDto category);
    
    // 카테고리 수정
    void update(CategoryDto category);
    
    // 카테고리 삭제
    void delete(@Param("id") Integer id);
}