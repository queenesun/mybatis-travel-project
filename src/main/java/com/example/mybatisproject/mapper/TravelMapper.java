package com.example.mybatisproject.mapper;

import com.example.mybatisproject.dto.TravelDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TravelMapper {
    // 전체 조회
    List<TravelDto> findAll();

    // 상세 조회
    TravelDto findById(@Param("id") Integer id);

    // 생성
    void insert(TravelDto travel);

    // 수정
    void update(TravelDto travel);

    // 삭제
    void delete(@Param("id") Integer id);

    // 동적 쿼리
    List<TravelDto> searchTravels(
            @Param("location") String location,
            @Param("minRating") String minRating,
            @Param("maxRating") String maxRating,
            @Param("categoryIds") List<Integer> categoryIds,
            @Param("sort") String sort
    );
}
