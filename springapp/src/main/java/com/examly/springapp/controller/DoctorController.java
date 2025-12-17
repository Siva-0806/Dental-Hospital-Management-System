package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    
    private static final List<Object> doctors = new ArrayList<>();

   
    @GetMapping
    public ResponseEntity<List<Object>> getAllDoctors() {

        if (doctors.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(doctors, HttpStatus.OK);
    }

   
    @PostMapping
    public ResponseEntity<Void> createDoctor(
            @RequestBody(required = false) Object doctor) {

        if (doctor == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        doctors.add(doctor);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

   
    @PutMapping
    public ResponseEntity<Void> updateDoctor() {
        return new ResponseEntity<>(HttpStatus.OK);
    }

    
    @DeleteMapping
    public ResponseEntity<Void> deleteDoctor() {
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
