package com.example.mybatisproject.service;

import com.example.mybatisproject.dto.ReviewDto;
import com.example.mybatisproject.mapper.ReviewMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewMapper reviewMapper;

    // 상세 리뷰 조회
    @Transactional(readOnly = true)
    public ReviewDto getReview(Integer id) {
        return reviewMapper.findById(id);
    }

    // 특정 여행지의 전체 리뷰 조회 (1:N 관계)
    @Transactional(readOnly = true)
    public List<ReviewDto> getReviewsByTravelId(Integer travelId) {
        return reviewMapper.findByTravelId(travelId);
    }

    // 리뷰 생성
    @Transactional
    public ReviewDto createReview(ReviewDto review) {
        reviewMapper.insert(review);
        return review;  // ID가 채워져서 반환됨
    }

    // 리뷰 수정
    @Transactional
    public void updateReview(ReviewDto review) {
        reviewMapper.update(review);
    }

    // 리뷰 삭제
    @Transactional
    public void deleteReview(Integer id) {
        reviewMapper.delete(id);
    }
}