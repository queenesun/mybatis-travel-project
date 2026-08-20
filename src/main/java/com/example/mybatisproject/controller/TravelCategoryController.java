package com.example.mybatisproject.controller;

import com.example.mybatisproject.dto.CategoryDto;
import com.example.mybatisproject.dto.TravelDto;
import com.example.mybatisproject.service.TravelCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/travel-category")
@RequiredArgsConstructor
public class TravelCategoryController {

    private final TravelCategoryService travelCategoryService;

    // 특정 여행지의 카테고리 목록 조회
    @GetMapping("/travel/{travelId}")
    public List<CategoryDto> getCategoriesByTravelId(@PathVariable Integer travelId) {
        return travelCategoryService.getCategoriesByTravelId(travelId);
    }

    // 특정 카테고리의 여행지 목록 조회
    @GetMapping("/category/{categoryId}")
    public List<TravelDto> getTravelsByCategoryId(@PathVariable Integer categoryId) {
        return travelCategoryService.getTravelsByCategoryId(categoryId);
    }

    // 특정 여행지에 카테고리 추가
    @PostMapping("/{travelId}/{categoryId}")
    public void addCategoryToTravel(
        @PathVariable Integer travelId,
        @PathVariable Integer categoryId
    ) {
        travelCategoryService.addCategoryToTravel(travelId, categoryId);
    }

    // 특정 여행지에서 카테고리 제거
    @DeleteMapping("/{travelId}/{categoryId}")
    public void removeCategoryFromTravel(
        @PathVariable Integer travelId,
        @PathVariable Integer categoryId
    ) {
        travelCategoryService.removeCategoryFromTravel(travelId, categoryId);
    }
}