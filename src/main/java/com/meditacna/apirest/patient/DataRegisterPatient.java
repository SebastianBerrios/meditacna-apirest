package com.meditacna.apirest.patient;

import com.meditacna.apirest.address.DataAddress;
import com.meditacna.apirest.gender.Gender;

public record DataRegisterPatient(
        String name,
        String lastName,
        Integer age,
        Gender gender,
        Integer dni,
        Integer phone,
        String email,
        DataAddress dataAddress
) {
}
