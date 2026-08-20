package com.example.mybatisproject.service;

import com.example.mybatisproject.dto.TravelDto;
import com.example.mybatisproject.mapper.TravelMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TravelService {
    private final TravelMapper travelMapper;

    @Transactional(readOnly = true)
    public List<TravelDto> getAllTravels() {
        return travelMapper.findAll();
    }

    @Transactional(readOnly = true)
    public TravelDto getTravel(Integer id) {
        return travelMapper.findById(id);
    }

    @Transactional
    public TravelDto createTravel(TravelDto travel) {
        travelMapper.insert(travel);
        return travel; // ID가 채워져서 반환됨
    }

    @Transactional
    public void updateTravel(TravelDto travel) {
        travelMapper.update(travel);
    }

    @Transactional
    public void deleteTravel(Integer id) {
        travelMapper.delete(id);
    }
}
