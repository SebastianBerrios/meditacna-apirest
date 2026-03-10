package com.meditacna.apirest.address;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DataAddress(
        @NotBlank String street,
        @NotNull Integer number,
        String complemet,
        @NotBlank String reference,
        @NotBlank String department,
        @NotBlank String province,
        @NotBlank String district
) {
}