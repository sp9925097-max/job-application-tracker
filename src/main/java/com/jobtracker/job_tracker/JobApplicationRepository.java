package com.jobtracker.job_tracker;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long>{
	
	List<JobApplication> findByStatusIgnoreCase(String status);
	
	List<JobApplication> findByCompanyContainingIgnoreCase(String company);
	
	long countByStatusIgnoreCase(String status);
	
	List<JobApplication> findAllByOrderByCreatedAtDesc();
}
