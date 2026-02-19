package org.example.gp_solutions_hotels.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

public record HotelDetailDto(
        @Schema(description = "Hotel ID", example = "1")
        Long id,

        @Schema(description = "Hotel name", example = "DoubleTree by Hilton Minsk")
        String name,

        @Schema(description = "Hotel brand", example = "Hilton")
        String brand,

        @Schema(description = "Detailed description")
        String description,

        @Schema(description = "Structured address")
        AddressDto address,

        @Schema(description = "Contact information")
        ContactsDto contacts,

        @Schema(description = "Arrival and departure times")
        ArrivalTimeDto arrivalTime,

        @Schema(description = "List of available amenities", example = "[\"Free WiFi\", \"Gym\", \"Restaurant\"]")
        List<String> amenities
) {}