package com.nt.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Job;
import com.nt.repository.IJobRepository;

@Service
public class JobService {

	@Autowired
	private IJobRepository repo;
	
	public Job addJobDetails(Job job) {
		return repo.save(job);
	}
	
	public List<Job> getAllJobDetails() {
		return repo.findAll();
	}
	
	public Job getJobById(Integer id) {
		Optional<Job> byId = repo.findById(id);
		if(byId.isPresent()) {
			Job job2 = byId.get();
			return job2;
		}
		return null;
	}
	
	public String updateCourseById(Integer id,Job job) {
		Optional<Job> byId = repo.findById(id);
		if(byId.isPresent()) {
			Job job2 = byId.get();
			job2.setJobtitle(job.getJobtitle());
			job2.setCompanyname(job.getCompanyname());
			job2.setLocation(job.getLocation());
			job2.setSalary(job.getSalary());
			job2.setExperienceRequired(job.getExperienceRequired());
			 repo.save(job2);
			return "Job updated Succesfully....";
		}
		return "Id not Matched";
	}
	
	
	public void deleteJob(Integer id) {
		Optional<Job> byId = repo.findById(id);
		if(byId.isPresent()) {
		 repo.deleteById(id);
		}
	}
}
