package org.example.gp_solutions_hotels.service.impl;

import org.example.gp_solutions_hotels.dto.HotelCreateDto;
import org.example.gp_solutions_hotels.dto.HotelDetailDto;
import org.example.gp_solutions_hotels.dto.HotelShortDto;
import org.example.gp_solutions_hotels.exception.ResourceNotFoundException;
import org.example.gp_solutions_hotels.mapper.HotelMapper;
import org.example.gp_solutions_hotels.model.Hotel;
import org.example.gp_solutions_hotels.repository.HotelRepository;
import org.example.gp_solutions_hotels.util.TestConstants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class HotelServiceImplTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private HotelMapper hotelMapper;

    @InjectMocks
    private HotelServiceImpl hotelService;

    private Hotel hotel;

    @BeforeEach
    void setUp() {
        hotel = new Hotel();
        hotel.setId(TestConstants.HOTEL_ID);
        hotel.setName(TestConstants.HOTEL_NAME);
        hotel.setBrand(TestConstants.HOTEL_BRAND);
        hotel.setDescription(TestConstants.HOTEL_DESCRIPTION);
    }

    @Test
    void getAllHotels_shouldReturnShortDtos() {
        HotelShortDto dto =
                new HotelShortDto(
                        TestConstants.HOTEL_ID,
                        TestConstants.HOTEL_NAME,
                        null,
                        null,
                        null
                );

        when(hotelRepository.findAll()).thenReturn(List.of(hotel));
        when(hotelMapper.toShortDto(hotel)).thenReturn(dto);

        List<HotelShortDto> result = hotelService.getAllHotels();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).id()).isEqualTo(TestConstants.HOTEL_ID);

        verify(hotelRepository).findAll();
        verify(hotelMapper).toShortDto(hotel);
    }

    @Test
    void getHotelById_shouldReturnDetailDto() {
        HotelDetailDto detailDto = mock(HotelDetailDto.class);

        when(hotelRepository.findById(TestConstants.HOTEL_ID))
                .thenReturn(Optional.of(hotel));
        when(hotelMapper.toDetailDto(hotel)).thenReturn(detailDto);

        HotelDetailDto result =
                hotelService.getHotelById(TestConstants.HOTEL_ID);

        assertThat(result).isNotNull();
        verify(hotelRepository).findById(TestConstants.HOTEL_ID);
        verify(hotelMapper).toDetailDto(hotel);
    }

    @Test
    void getHotelById_shouldThrowException_whenNotFound() {
        when(hotelRepository.findById(TestConstants.NOT_EXISTING_ID))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                                   hotelService.getHotelById(TestConstants.NOT_EXISTING_ID))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining(TestConstants.HOTEL_NOT_FOUND_MESSAGE);

        verify(hotelRepository)
                .findById(TestConstants.NOT_EXISTING_ID);
    }

    @Test
    void search_shouldReturnFilteredResults() {
        HotelShortDto dto =
                new HotelShortDto(
                        TestConstants.HOTEL_ID,
                        TestConstants.HOTEL_NAME,
                        null,
                        null,
                        null
                );

        when(hotelRepository.findAll(any(Specification.class)))
                .thenReturn(List.of(hotel));
        when(hotelMapper.toShortDto(hotel)).thenReturn(dto);

        List<HotelShortDto> result =
                hotelService.search(
                        TestConstants.HOTEL_NAME,
                        null,
                        null,
                        null,
                        null
                );

        assertThat(result).hasSize(1);
        verify(hotelRepository).findAll(any(Specification.class));
    }

    @Test
    void createHotel_shouldSaveAndReturnShortDto() {
        HotelCreateDto createDto = mock(HotelCreateDto.class);

        HotelShortDto shortDto =
                new HotelShortDto(
                        TestConstants.HOTEL_ID,
                        TestConstants.HOTEL_NAME,
                        null,
                        null,
                        null
                );

        when(hotelMapper.toEntity(createDto)).thenReturn(hotel);
        when(hotelRepository.save(hotel)).thenReturn(hotel);
        when(hotelMapper.toShortDto(hotel)).thenReturn(shortDto);

        HotelShortDto result = hotelService.createHotel(createDto);

        assertThat(result.id()).isEqualTo(TestConstants.HOTEL_ID);
        verify(hotelRepository).save(hotel);
    }

    @Test
    void addAmenities_shouldAddAmenities() {
        hotel.setAmenities(new ArrayList<>());

        when(hotelRepository.findById(TestConstants.HOTEL_ID))
                .thenReturn(Optional.of(hotel));

        hotelService.addAmenities(
                TestConstants.HOTEL_ID,
                TestConstants.AMENITIES_LIST
        );

        assertThat(hotel.getAmenities())
                .containsAll(TestConstants.AMENITIES_LIST);

        verify(hotelRepository).save(hotel);
    }

    @Test
    void addAmenities_shouldThrowException_whenHotelNotFound() {
        when(hotelRepository.findById(TestConstants.NOT_EXISTING_ID))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                                   hotelService.addAmenities(
                                           TestConstants.NOT_EXISTING_ID,
                                           TestConstants.AMENITIES_LIST
                                   ))
                .isInstanceOf(ResourceNotFoundException.class);

        verify(hotelRepository)
                .findById(TestConstants.NOT_EXISTING_ID);
    }

    @Test
    void getHistogram_shouldThrowException_whenParamInvalid() {
        assertThatThrownBy(() ->
                                   hotelService.getHistogram(
                                           TestConstants.HISTOGRAM_INVALID_PARAM
                                   ))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
