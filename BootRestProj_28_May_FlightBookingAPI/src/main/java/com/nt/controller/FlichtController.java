package com.nt.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Flight;

@RestController
@RequestMapping("/api/flight")
public class FlichtController {

	@GetMapping("/get")
	public ResponseEntity<Flight> getFlight(@RequestBody Flight flight){
		return new ResponseEntity("Flight details fetched"+ flight,HttpStatus.OK);
	}
	
	@PostMapping("/book")
	public ResponseEntity<String> bookFlight(@RequestBody Flight flight){
		return ResponseEntity.ok("Flight booked successfully"+flight);
	}
	
	@PostMapping("/update/{id}")
	public ResponseEntity<Flight> updateFlight(@PathVariable int id, @RequestBody Flight flight){
		return new ResponseEntity("Flight booking updated successfully"+ flight,HttpStatus.OK);
	}
	
	@PostMapping("/delete/{id}")
	public ResponseEntity<Flight> deleteFlight(@PathVariable int id){
		return new ResponseEntity("Flight booking deleted successfully",HttpStatus.OK);
	}
}
