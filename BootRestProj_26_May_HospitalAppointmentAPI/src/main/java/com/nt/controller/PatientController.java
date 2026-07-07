package com.nt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Patient;

@RestController
@RequestMapping("/api/patient")
public class PatientController {

	@GetMapping("/view")
	public String viewPatient() {
		return "Appointment fetched";
	}
	
	@PostMapping("/add")
	public String register(@RequestBody Patient patient) {
		return "Appointment booked: " +patient;
	}
	
	@PutMapping("/update/{patientName}")
	public String updateData(@RequestBody Patient patient,@PathVariable String patientName) {
		return "Appointment updated: "+patient;
	}
}
