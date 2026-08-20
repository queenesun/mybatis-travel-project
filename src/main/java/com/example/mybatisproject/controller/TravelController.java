package com.example.mybatisproject.controller;

import com.example.mybatisproject.dto.TravelDto;
import com.example.mybatisproject.service.TravelService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/travels")
@RequiredArgsConstructor
public class TravelController {
    private final TravelService travelService;

    // 전체 조회
    @GetMapping
    public List<TravelDto> getAllTravels() {
        return travelService.getAllTravels();
    }

    // 상세 조회
//    @GetMapping("/{id}")
//    public TravelDto getTravel(@PathVariable Integer id) {
//        return travelService.createTravel(travel);
//    }
    @GetMapping("/{id}")
    public TravelDto getTravel(@PathVariable Integer id) {
        return travelService.getTravel(id);
    }

    // 생성
    @PostMapping
    public TravelDto createTravel(@RequestBody TravelDto travel) {
        return travelService.createTravel(travel);
    }

    // 수정
    @PutMapping("/{id}")
    public void updateTravel(@PathVariable Integer id, @RequestBody TravelDto travel) {
        travel.setId(id);
        travelService.updateTravel(travel);
    }

    // 삭제
    @DeleteMapping("/{id}")
    public void deleteTravel(@PathVariable Integer id) {
        travelService.deleteTravel(id);
    }
}
