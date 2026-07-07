package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.entity.Job;

@Repository
public interface IJobRepository extends JpaRepository<Job, Integer>{

}
