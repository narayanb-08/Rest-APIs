package com.nt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Job_Details")
public class Job {
	@Id
	private Integer jobId;
	private String jobtitle;
	private String companyname;
	private String location;
	private Double salary;
	private Boolean experienceRequired;
}
