package com.nt.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Employee;

@RestController
@RequestMapping("/api/emp")
public class EmployeeController {

	@GetMapping("/get")
	public String getEmployeeList() {
		return "Employee details fetched";
	}

	@PostMapping("/add")
	public String addEmployee(@RequestBody Employee emp) {
		return "Employee Added Successfully";
	}

	@PutMapping("/update/{id}")
	public String updateEmployee(@PathVariable int id,@RequestBody Employee emp) {
		return "Employee updated Successfully"+emp;
	}
	
	@DeleteMapping("/delete")
	public String deleteEmployee(@RequestBody int id) {
		return "Employee Deleted Successfully";
	}
}