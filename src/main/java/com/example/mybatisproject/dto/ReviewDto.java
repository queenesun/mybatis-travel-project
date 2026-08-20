package com.example.mybatisproject.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReviewDto {
    private Integer id;
    private Integer travelId;
    private String comment;
    private Integer score;
    private LocalDateTime createdAt;
}
