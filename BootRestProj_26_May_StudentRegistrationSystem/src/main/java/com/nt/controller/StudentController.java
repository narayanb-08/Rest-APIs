package com.nt.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
public class StudentController {

	List<Student> students = new ArrayList<Student>();
	
	@GetMapping("/student")
	public List<Student> getMethodName() {
		students.forEach(System.out::println);
		return students;
	}
	
	@PostMapping("/add")
	public Student postMethodName(@RequestBody Student student) {
		
		students.add(student);
		System.out.println(student.toString());
		return student;
	}
	@PostMapping("/addAll")
	public List<Student> postMethodAll(@RequestBody List<Student> student) {
		
		students.addAll(student);
		System.out.println(student.toString());
		return student;
	}
	
	@PutMapping("/student/{id}")
	public Student updateStudent(@PathVariable Integer id, @RequestBody Student student) {
		for (Student s : students) {
			if(s.getId().equals(id)) {
				s.setName(student.getName());
				s.setCourse(student.getCourse());
				s.setEmail(student.getEmail());
				
				return s;
			}
		}
		
		students.add(student);
		return student;
	}
	
	
}
