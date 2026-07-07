package com.nt.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Mobile;
import com.nt.service.MobileService;

@RestController
@RequestMapping("/api/mobile")
public class MobileController {
	@Autowired
	private MobileService service;
	
	@PostMapping("/insert")
	public Mobile insertMobile(@RequestBody Mobile mobile) {
		return service.addMobile(mobile);
	}
	
	@GetMapping("/get/{id}")
	public Optional<Mobile> getMobileById(@PathVariable int id,@RequestBody Mobile mobile){
		return service.showMobile(id);
	}
	
	@PutMapping("/update/{id}")
	public Mobile updateMobile(@PathVariable int id,@RequestBody Mobile mobile) {
		return service.updateMobile(id, mobile);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteMobile(@PathVariable int id) {
		 service.deleteMobile(id);
	}
}
