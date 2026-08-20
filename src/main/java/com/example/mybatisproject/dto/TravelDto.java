package com.example.mybatisproject.dto;

import lombok.Data;

@Data // Getter, Setter, toString() 등 포함
public class TravelDto {
    private Integer id;
    private String name; // 여행지 이름
    private String location;
    private Integer rating;
    private String description;
}

