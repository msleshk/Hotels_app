package org.example.gp_solutions_hotels.util;

import java.util.List;

public final class TestConstants {

    private TestConstants() {
    }

    public static final Long HOTEL_ID = 1L;
    public static final Long NOT_EXISTING_ID = 999L;

    public static final String HOTEL_NAME = "Test Hotel";
    public static final String HOTEL_BRAND = "Test Brand";
    public static final String HOTEL_DESCRIPTION = "Test Description";

    public static final String AMENITY_WIFI = "Free WiFi";
    public static final String AMENITY_PARKING = "Free parking";

    public static final List<String> AMENITIES_LIST =
            List.of(AMENITY_WIFI, AMENITY_PARKING);

    public static final String HISTOGRAM_BRAND_PARAM = "brand";
    public static final String HISTOGRAM_INVALID_PARAM = "invalid";

    public static final String HISTOGRAM_BRAND_KEY = "Hilton";
    public static final Long HISTOGRAM_COUNT = 2L;

    public static final String HOTEL_NOT_FOUND_MESSAGE =
            "Hotel not found with id: ";

    public static final Integer HOUSE_NUMBER = 10;
    public static final String STREET = "Main Street";
    public static final String CITY = "New York";
    public static final String COUNTRY = "USA";
    public static final String POST_CODE = "10001";

    public static final String PHONE = "+123456789";
    public static final String EMAIL = "test@mail.com";

    public static final String CHECK_IN = "14:00";
    public static final String CHECK_OUT = "12:00";

    public static final Long SECOND_HOTEL_ID = 2L;
    public static final String SECOND_BRAND = "Second Brand";
    public static final String SECOND_CITY = "Los Angeles";
    public static final String SECOND_COUNTRY = "USA";

}
