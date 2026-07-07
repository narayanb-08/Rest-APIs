package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Student;
import com.nt.exception.StudentNotFoundException;
import com.nt.repository.IStudentRepository;

@Service
public class StudentService {
	@Autowired
	private IStudentRepository repo;
	
	
	public Student add(Student student) {
		return repo.save(student);
	}
	
	
	public List<Student> get() {
		return repo.findAll();
	}
	
	
	public Optional<Student> getById(Integer id) {
		return repo.findById(id);
	}
	
	public Student updateEmail(Integer id, String email) throws StudentNotFoundException {

	    Student student = repo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

	    student.setEmail(email);
	    return repo.save(student);
	}
	
	
	public Student update(Integer id,Student student) {
		boolean isAvailable = repo.existsById(id);
		if(isAvailable) {
			return repo.save(student);
		}
		else {
			throw new RuntimeException("Id Not Found");
		}
	}
	
	
	public void delete(Integer id) {
		repo.deleteById(id);
	}
}
