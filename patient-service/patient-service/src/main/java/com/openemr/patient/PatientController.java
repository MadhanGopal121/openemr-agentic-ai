package com.openemr.patient;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final List<Patient> patients = new ArrayList<>();

    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of(
            "message", "Welcome to OpenEMR AI Patient Service"
        );
    }

    @PostMapping
    public Patient registerPatient(@RequestBody Patient patient) {
        patient.setId((long) (patients.size() + 1));
        patients.add(patient);
        return patient;
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patients;
    }
}
