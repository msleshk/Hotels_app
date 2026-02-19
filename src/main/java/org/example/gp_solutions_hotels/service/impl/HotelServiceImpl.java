package org.example.gp_solutions_hotels.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.gp_solutions_hotels.dto.HotelCreateDto;
import org.example.gp_solutions_hotels.dto.HotelDetailDto;
import org.example.gp_solutions_hotels.dto.HotelShortDto;
import org.example.gp_solutions_hotels.exception.ResourceNotFoundException;
import org.example.gp_solutions_hotels.mapper.HotelMapper;
import org.example.gp_solutions_hotels.model.Hotel;
import org.example.gp_solutions_hotels.repository.HotelRepository;
import org.example.gp_solutions_hotels.service.HotelService;
import org.example.gp_solutions_hotels.service.HotelSpecification;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    @Override
    @Transactional(readOnly = true)
    public List<HotelShortDto> getAllHotels() {
        return hotelRepository.findAll().stream()
                .map(hotelMapper::toShortDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HotelDetailDto getHotelById(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + id));
        return hotelMapper.toDetailDto(hotel);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HotelShortDto> search(String name, String brand, String city, String country, List<String> amenities) {
        Specification<Hotel> spec = HotelSpecification.search(name, brand, city, country, amenities);
        return hotelRepository.findAll(spec).stream()
                .map(hotelMapper::toShortDto)
                .toList();
    }

    @Override
    @Transactional
    public HotelShortDto createHotel(HotelCreateDto dto) {
        Hotel hotel = hotelMapper.toEntity(dto);
        Hotel savedHotel = hotelRepository.save(hotel);
        return hotelMapper.toShortDto(savedHotel);
    }

    @Override
    @Transactional
    public void addAmenities(Long id, List<String> newAmenities) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + id));

        if (newAmenities != null && !newAmenities.isEmpty()) {
            hotel.getAmenities().addAll(newAmenities);
            hotelRepository.save(hotel);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Long> getHistogram(String param) {
        List<Object[]> results;

        results = switch (param.toLowerCase()) {
            case "brand" -> hotelRepository.countByBrand();
            case "city" -> hotelRepository.countByCity();
            case "country" -> hotelRepository.countByCountry();
            case "amenities" -> hotelRepository.countByAmenities();
            default -> throw new IllegalArgumentException("Unknown histogram parameter: " + param);
        };

        return results.stream()
                .collect(Collectors.toMap(
                        row -> (String) row[0],
                        row -> (Long) row[1]
                ));
    }
}