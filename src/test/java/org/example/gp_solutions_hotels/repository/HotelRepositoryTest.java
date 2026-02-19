package org.example.gp_solutions_hotels.repository;

import org.example.gp_solutions_hotels.model.*;
import org.example.gp_solutions_hotels.util.TestConstants;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class HotelRepositoryTest {

    @Autowired
    private HotelRepository hotelRepository;

    private Hotel createHotel(String brand, String city, String country) {

        Address address = new Address();
        address.setHouseNumber(TestConstants.HOUSE_NUMBER);
        address.setStreet(TestConstants.STREET);
        address.setCity(city);
        address.setCountry(country);
        address.setPostCode(TestConstants.POST_CODE);

        Contacts contacts = new Contacts();
        contacts.setPhone(TestConstants.PHONE);
        contacts.setEmail(TestConstants.EMAIL);

        ArrivalTime arrivalTime = new ArrivalTime();
        arrivalTime.setCheckIn(TestConstants.CHECK_IN);
        arrivalTime.setCheckOut(TestConstants.CHECK_OUT);

        Hotel hotel = new Hotel();
        hotel.setName(TestConstants.HOTEL_NAME);
        hotel.setBrand(brand);
        hotel.setDescription(TestConstants.HOTEL_DESCRIPTION);
        hotel.setAddress(address);
        hotel.setContacts(contacts);
        hotel.setArrivalTime(arrivalTime);
        hotel.setAmenities(new ArrayList<>(TestConstants.AMENITIES_LIST));

        return hotel;
    }

    @Test
    void countByBrand_shouldReturnCorrectCounts() {
        hotelRepository.save(createHotel(TestConstants.HOTEL_BRAND,
                                         TestConstants.CITY, TestConstants.COUNTRY));

        hotelRepository.save(createHotel(TestConstants.HOTEL_BRAND,
                                         TestConstants.SECOND_CITY, TestConstants.COUNTRY));

        List<Object[]> result = hotelRepository.countByBrand();

        assertThat(result).isNotEmpty();
        assertThat(result.get(0)[0]).isEqualTo(TestConstants.HOTEL_BRAND);
        assertThat(result.get(0)[1]).isEqualTo(2L);
    }

    @Test
    void countByCity_shouldReturnCorrectCounts() {
        hotelRepository.save(createHotel(TestConstants.HOTEL_BRAND,
                                         TestConstants.CITY, TestConstants.COUNTRY));

        List<Object[]> result = hotelRepository.countByCity();

        assertThat(result.get(0)[0]).isEqualTo(TestConstants.CITY);
        assertThat(result.get(0)[1]).isEqualTo(1L);
    }
}
