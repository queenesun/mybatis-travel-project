package com.example.mybatisproject.mapper;

import com.example.mybatisproject.dto.ReviewDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ReviewMapper {
    
    // 상세 리뷰 조회
    ReviewDto findById(@Param("id") Integer id);
    
    // 특정 여행지의 전체 리뷰 조회 (1:N 관계)
    List<ReviewDto> findByTravelId(@Param("travelId") Integer travelId);
    
    // 리뷰 생성
    void insert(ReviewDto review);
    
    // 리뷰 수정
    void update(ReviewDto review);
    
    // 리뷰 삭제
    void delete(@Param("id") Integer id);
}