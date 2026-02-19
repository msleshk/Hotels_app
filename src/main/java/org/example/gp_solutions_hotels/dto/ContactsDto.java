package org.example.gp_solutions_hotels.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record ContactsDto(
        @Schema(description = "Phone number", example = "+375 17 309-80-00")
        @NotBlank(message = "Phone number is required")
        String phone,

        @Schema(description = "Email address", example = "doubletreeminsk.info@hilton.com")
        @NotBlank(message = "Email is required")
        String email
) {}
