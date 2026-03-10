package com.meditacna.apirest.doctor;

import com.meditacna.apirest.address.Address;
import com.meditacna.apirest.gender.Gender;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Table(name = "doctors")
@Entity(name = "Doctor")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String lastName;

    private Integer age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private Integer dni;

    @Enumerated(EnumType.STRING)
    private Speciality speciality;

    private Integer phone;

    private String email;

    @Embedded
    private Address address;

    public Doctor(DataRegisterDoctor data) {
        this.id = null;
        this.name = data.name();
        this.lastName = data.lastName();
        this.age = data.age();
        this.gender = data.gender();
        this.dni = data.dni();
        this.speciality = data.speciality();
        this.phone = data.phone();
        this.email = data.email();
        this.address = new Address(data.address());
    }
}
