package com.meditacna.apirest.controller;

import com.meditacna.apirest.doctor.DataListDoctor;
import com.meditacna.apirest.doctor.DataRegisterDoctor;
import com.meditacna.apirest.doctor.Doctor;
import com.meditacna.apirest.doctor.DoctorRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepository;

    @Transactional
    @PostMapping
    public void register (@RequestBody @Valid DataRegisterDoctor data) {
        doctorRepository.save(new Doctor(data));
    }

    @GetMapping
    public List<DataListDoctor> getDoctors() {
        return doctorRepository.findAll().stream()
                .map(DataListDoctor::new)
                .toList();
    }
}