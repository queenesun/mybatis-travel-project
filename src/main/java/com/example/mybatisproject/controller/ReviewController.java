package com.example.mybatisproject.controller;

import com.example.mybatisproject.dto.ReviewDto;
import com.example.mybatisproject.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // 상세 리뷰 조회
    @GetMapping("/{id}")
    public ReviewDto getReview(@PathVariable Integer id) {
        return reviewService.getReview(id);
    }

    // 특정 여행지의 전체 리뷰 조회 (1:N 관계)
    @GetMapping("/travel/{travelId}")
    public List<ReviewDto> getReviewsByTravelId(@PathVariable Integer travelId) {
        return reviewService.getReviewsByTravelId(travelId);
    }

    // 리뷰 생성
    @PostMapping
    public ReviewDto createReview(@RequestBody ReviewDto review) {
        return reviewService.createReview(review);
    }

    // 리뷰 수정
    @PutMapping("/{id}")
    public void updateReview(@PathVariable Integer id, @RequestBody ReviewDto review) {
        review.setId(id);
        reviewService.updateReview(review);
    }

    // 리뷰 삭제
    @DeleteMapping("/{id}")
    public void deleteReview(@PathVariable Integer id) {
        reviewService.deleteReview(id);
    }
}