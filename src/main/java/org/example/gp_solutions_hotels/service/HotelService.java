package org.example.gp_solutions_hotels.service;

import org.example.gp_solutions_hotels.dto.HotelCreateDto;
import org.example.gp_solutions_hotels.dto.HotelDetailDto;
import org.example.gp_solutions_hotels.dto.HotelShortDto;

import java.util.List;
import java.util.Map;

public interface HotelService {

    List<HotelShortDto> getAllHotels();

    HotelDetailDto getHotelById(Long id);

    List<HotelShortDto> search(String name, String brand, String city, String country, List<String> amenities);

    HotelShortDto createHotel(HotelCreateDto dto);

    void addAmenities(Long id, List<String> amenities);

    Map<String, Long> getHistogram(String param);
}