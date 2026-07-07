package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.entity.Student;

@Repository
public interface IStudentRepository extends JpaRepository<Student, Integer>{

}
