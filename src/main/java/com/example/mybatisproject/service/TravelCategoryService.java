package com.example.mybatisproject.service;

import com.example.mybatisproject.dto.CategoryDto;
import com.example.mybatisproject.dto.TravelDto;
import com.example.mybatisproject.mapper.TravelCategoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TravelCategoryService {

    private final TravelCategoryMapper travelCategoryMapper;

    // 특정 여행지의 카테고리 목록 조회
    @Transactional(readOnly = true)
    public List<CategoryDto> getCategoriesByTravelId(Integer travelId) {
        return travelCategoryMapper.findCategoriesByTravelId(travelId);
    }

    // 특정 카테고리의 여행지 목록 조회
    @Transactional(readOnly = true)
    public List<TravelDto> getTravelsByCategoryId(Integer categoryId) {
        return travelCategoryMapper.findTravelsByCategoryId(categoryId);
    }

    // 특정 여행지에 카테고리 추가
    @Transactional
    public void addCategoryToTravel(Integer travelId, Integer categoryId) {
        travelCategoryMapper.insertTravelCategory(travelId, categoryId);
    }

    // 특정 여행지에서 카테고리 제거
    @Transactional
    public void removeCategoryFromTravel(Integer travelId, Integer categoryId) {
        travelCategoryMapper.deleteTravelCategory(travelId, categoryId);
    }
}