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

import com.nt.entity.Course;
import com.nt.service.CourseService;

@RestController
@RequestMapping("/api-course")
public class CourseController {

	@Autowired
	private CourseService service;
	
	@PostMapping("/add")
	public Course registerCourse(@RequestBody Course course) {
		return service.addCourse(course);
	}
	
	@GetMapping("/getAll")
	public List<Course> gelAll(){
		return service.getCourse();
	}
	
	@GetMapping("/getById")
	public Course getById(@PathVariable Integer id) {
		return service.getCourseById(id);
	}
	
	@PutMapping("/update")
	public String modifyById(@PathVariable Integer id,@RequestBody Course course) {
		return service.updateCourseById(id,course);
	}
	
	@DeleteMapping("/delete")
	public void deleteCourse(@PathVariable Integer id) {
		service.deleteCourse(id);
	}
}
