package com.nt.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Student;
import com.nt.exception.StudentNotFoundException;
import com.nt.service.StudentService;

@RestController
@RequestMapping("/api-student")
@CrossOrigin("*")
public class StudentController {
	@Autowired
	private StudentService service;
	
	@PostMapping("/add")
	public Student insertStudent(@RequestBody Student student) {
		return service.add(student);
	}
	
	@GetMapping("/getById/{id}")
	public Student viewStudent(@PathVariable Integer id) {
		try {
			return service.getById(id).orElseThrow(()->new StudentNotFoundException("Student Not Found"));
		} catch (StudentNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	@GetMapping("/getAll")
	public List<Student> viewStudent(){
		return service.get();
	}
	
	
	@PatchMapping("/email/{id}")
	public ResponseEntity<Student> updateEmail(@PathVariable Integer id, @RequestBody Map<String, String> request) throws StudentNotFoundException {

	    Student updatedStudent = service.updateEmail(id, request.get("email"));
	    return ResponseEntity.ok(updatedStudent);
	}
	
	
	@PutMapping("/update/{id}")
	public Student modifyById(@PathVariable Integer id,@RequestBody Student student) {
		return service.update(id, student);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteById(@PathVariable Integer id) {
		service.delete(id);
	}
}
