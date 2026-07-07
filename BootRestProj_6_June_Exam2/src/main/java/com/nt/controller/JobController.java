package com.nt.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Job;
import com.nt.service.JobService;

@RestController
@RequestMapping("/api-course")
public class JobController {

	@Autowired
	private JobService service;
	
	@PostMapping("/add")
	public Job registerCourse(@RequestBody Job job) {
		return service.addJobDetails(job);
	}
	
	@GetMapping("/getAll")
	public List<Job> getAll(){
		return service.getAllJobDetails();
	}
	
	@GetMapping("/getById")
	public Job getById(@PathVariable Integer id) {
		return service.getJobById(id);
	}
	
	@PutMapping("/update")
	public String modifyById(@PathVariable Integer id,@RequestBody Job job) {
		return service.updateCourseById(id,job);
	}
	
	@DeleteMapping("/delete")
	public void deleteCourse(@PathVariable Integer id) {
		service.deleteJob(id);
	}
}
