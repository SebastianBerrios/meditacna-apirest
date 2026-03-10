package com.meditacna.apirest.controller;

import com.meditacna.apirest.doctor.DataRegisterDoctor;
import com.meditacna.apirest.patient.DataRegisterPatient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @PostMapping
    public void register (@RequestBody DataRegisterPatient json) {
        System.out.println(json);
    }
}
