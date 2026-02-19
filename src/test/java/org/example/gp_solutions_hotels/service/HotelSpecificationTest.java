package org.example.gp_solutions_hotels.service;

import org.example.gp_solutions_hotels.model.*;
import org.example.gp_solutions_hotels.repository.HotelRepository;
import org.example.gp_solutions_hotels.util.TestConstants;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class HotelSpecificationTest {

    @Autowired
    private HotelRepository hotelRepository;

    @Test
    void search_shouldFilterByName() {

        Address address = new Address();
        address.setCity(TestConstants.CITY);
        address.setCountry(TestConstants.COUNTRY);

        Hotel hotel = new Hotel();
        hotel.setName(TestConstants.HOTEL_NAME);
        hotel.setBrand(TestConstants.HOTEL_BRAND);
        hotel.setAddress(address);
        hotel.setAmenities(new ArrayList<>(TestConstants.AMENITIES_LIST));

        hotelRepository.save(hotel);

        List<Hotel> result =
                hotelRepository.findAll(
                        HotelSpecification.search(
                                TestConstants.HOTEL_NAME,
                                null,
                                null,
                                null,
                                null
                        )
                );

        assertThat(result).hasSize(1);
    }

    @Test
    void search_shouldFilterByCityAndAmenities() {

        Address address = new Address();
        address.setCity(TestConstants.CITY);
        address.setCountry(TestConstants.COUNTRY);

        Hotel hotel = new Hotel();
        hotel.setName(TestConstants.HOTEL_NAME);
        hotel.setBrand(TestConstants.HOTEL_BRAND);
        hotel.setAddress(address);
        hotel.setAmenities(new ArrayList<>(TestConstants.AMENITIES_LIST));

        hotelRepository.save(hotel);

        List<Hotel> result =
                hotelRepository.findAll(
                        HotelSpecification.search(
                                null,
                                null,
                                TestConstants.CITY,
                                null,
                                TestConstants.AMENITIES_LIST
                        )
                );

        assertThat(result).hasSize(1);
    }
}
