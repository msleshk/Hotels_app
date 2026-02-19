package org.example.gp_solutions_hotels.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record HotelCreateDto(
        @Schema(description = "Hotel name", example = "DoubleTree by Hilton Minsk")
        @NotBlank(message = "Name is required")
        String name,

        @Schema(description = "Hotel description", example = "Luxurious rooms with a view...")
        String description,

        @Schema(description = "Hotel brand", example = "Hilton")
        @NotBlank(message = "Brand is required")
        String brand,

        @Schema(description = "Structured address")
        @NotNull(message = "Address is required")
        @Valid
        AddressDto address,

        @Schema(description = "Contact information")
        @NotNull(message = "Contacts are required")
        @Valid
        ContactsDto contacts,

        @Schema(description = "Arrival time rules")
        @NotNull(message = "Arrival time info is required")
        @Valid
        ArrivalTimeDto arrivalTime
) {}