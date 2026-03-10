package com.meditacna.apirest.doctor;

public record DataListDoctor(
        String name,
        String email,
        Integer dni,
        Speciality speciality
) {
    public DataListDoctor(Doctor doctor) {
        this(doctor.getName(), doctor.getEmail(), doctor.getDni(), doctor.getSpeciality());
    }
}
