package org.example.gp_solutions_hotels.mapper;

import org.example.gp_solutions_hotels.model.*;
import org.example.gp_solutions_hotels.util.TestConstants;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.assertj.core.api.Assertions.assertThat;

class HotelMapperTest {

    private final HotelMapper hotelMapper =
            Mappers.getMapper(HotelMapper.class);

    @Test
    void toShortDto_shouldMapCorrectly() {

        Address address = new Address();
        address.setHouseNumber(TestConstants.HOUSE_NUMBER);
        address.setStreet(TestConstants.STREET);
        address.setCity(TestConstants.CITY);
        address.setPostCode(TestConstants.POST_CODE);
        address.setCountry(TestConstants.COUNTRY);

        Contacts contacts = new Contacts();
        contacts.setPhone(TestConstants.PHONE);
        contacts.setEmail(TestConstants.EMAIL);

        Hotel hotel = new Hotel();
        hotel.setId(TestConstants.HOTEL_ID);
        hotel.setName(TestConstants.HOTEL_NAME);
        hotel.setBrand(TestConstants.HOTEL_BRAND);
        hotel.setAddress(address);
        hotel.setContacts(contacts);

        var dto = hotelMapper.toShortDto(hotel);

        assertThat(dto.id()).isEqualTo(TestConstants.HOTEL_ID);
        assertThat(dto.name()).isEqualTo(TestConstants.HOTEL_NAME);
        assertThat(dto.phone()).isEqualTo(TestConstants.PHONE);
        assertThat(dto.address()).contains(TestConstants.CITY);
    }

    @Test
    void formatAddressToString_shouldHandleNull() {
        String result = hotelMapper.formatAddressToString(null);
        assertThat(result).isEmpty();
    }
}
