package org.example.gp_solutions_hotels.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ContactsDto(

        @Schema(description = "Phone number", example = "+375 17 309-80-00")
        @NotBlank(message = "Phone number is required")
        @Pattern(
                regexp = "^\\+?[0-9\\-\\s()]{7,20}$",
                message = "Invalid phone number format"
        )
        String phone,

        @Schema(description = "Email address", example = "doubletreeminsk.info@hilton.com")
        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email
) {}
