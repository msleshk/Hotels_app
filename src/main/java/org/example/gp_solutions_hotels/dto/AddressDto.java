package org.example.gp_solutions_hotels.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AddressDto(
        @Schema(description = "House number", example = "9")
        @NotNull(message = "House number is required")
        Integer houseNumber,

        @Schema(description = "Street name", example = "Pobediteley Avenue")
        @NotBlank(message = "Street is required")
        String street,

        @Schema(description = "City name", example = "Minsk")
        @NotBlank(message = "City is required")
        String city,

        @Schema(description = "Country name", example = "Belarus")
        @NotBlank(message = "Country is required")
        String country,

        @Schema(description = "Postal code", example = "220004")
        @NotBlank(message = "Post code is required")
        String postCode
) {}