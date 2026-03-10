package com.meditacna.apirest.doctor;

import com.meditacna.apirest.address.DataAddress;
import com.meditacna.apirest.gender.Gender;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DataRegisterDoctor(
        @NotBlank String name,
        @NotBlank String lastName,
        @NotNull Integer age,
        @NotNull Gender gender,
        @NotNull Integer dni,
        @NotNull Speciality speciality,
        @NotNull Integer phone,
        @NotBlank @Email String email,
        @NotNull @Valid DataAddress address
) {
}
