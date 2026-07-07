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
@Table(name = "Course_Details")
public class Course {
	@Id
	private Integer courseId;
	private String courseName;
	private String trainerName;
	private Integer duration;
	private Double fee;
}
