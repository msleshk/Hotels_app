package org.example.gp_solutions_hotels.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record HotelShortDto(
        @Schema(description = "Hotel ID", example = "1")
        Long id,

        @Schema(description = "Hotel name", example = "DoubleTree by Hilton Minsk")
        String name,

        @Schema(description = "Short description of the hotel", example = "The DoubleTree by Hilton Hotel Minsk offers...")
        String description,

        @Schema(description = "Full address as a string", example = "9 Pobediteley Avenue, Minsk, 220004, Belarus")
        String address,

        @Schema(description = "Phone number", example = "+375 17 309-80-00")
        String phone
) {}