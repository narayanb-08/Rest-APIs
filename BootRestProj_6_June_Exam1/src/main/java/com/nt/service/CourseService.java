package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Course;
import com.nt.repository.ICourseRepository;

@Service
public class CourseService {

	@Autowired
	private ICourseRepository repo;
	
	public Course addCourse(Course course) {
		return repo.save(course);
	}
	
	public List<Course> getCourse() {
		return repo.findAll();
	}
	
	public Course getCourseById(Integer id) {
		Optional<Course> byId = repo.findById(id);
		if(byId.isPresent()) {
			Course course2 = byId.get();
			return course2;
		}
		return null;
	}
	
	public String updateCourseById(Integer id,Course course) {
		Optional<Course> byId = repo.findById(id);
		if(byId.isPresent()) {
			Course course2 = byId.get();
			course2.setCourseName(course.getCourseName());
			course2.setTrainerName(course.getTrainerName());
			course2.setDuration(course.getDuration());
			course2.setFee(course.getFee());
			 repo.save(course2);
			return "Course updated Succesfully....";
		}
		return "Id not Matched";
	}
	
	
	public void deleteCourse(Integer id) {
		Optional<Course> byId = repo.findById(id);
		if(byId.isPresent()) {
		 repo.deleteById(id);
		}
	}
}
