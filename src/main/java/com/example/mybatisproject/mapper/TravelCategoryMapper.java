package com.example.mybatisproject.mapper;

import com.example.mybatisproject.dto.CategoryDto;
import com.example.mybatisproject.dto.TravelDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TravelCategoryMapper {
    
    // 특정 여행지의 카테고리 목록 조회
    List<CategoryDto> findCategoriesByTravelId(@Param("travelId") Integer travelId);
    
    // 특정 카테고리의 여행지 목록 조회
    List<TravelDto> findTravelsByCategoryId(@Param("categoryId") Integer categoryId);
    
    // 특정 여행지에 카테고리 추가
    void insertTravelCategory(
        @Param("travelId") Integer travelId, 
        @Param("categoryId") Integer categoryId
    );
    
    // 특정 여행지에서 카테고리 제거
    void deleteTravelCategory(
        @Param("travelId") Integer travelId, 
        @Param("categoryId") Integer categoryId
    );
}