package com.jobtracker.job_tracker;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long>{
	
	List<JobApplication> findByStatusIgnoreCase(String status);
	
	List<JobApplication> findByCompanyContainingIgnoreCase(String company);
	
	long countByStatusIgnoreCase(String status);
	
	@Query("SELECT j FROM JobApplication j ORDER BY CASE WHEN j.createdAt IS NULL THEN 1 ELSE 0 END, j.createdAt DESC")
	List<JobApplication> findAllByOrderByCreatedAtDesc();
	Page<JobApplication> findByStatusIgnoreCase(String status, Pageable pageable);
	
	@Query("SELECT j FROM JobApplication j ORDER BY CASE WHEN j.createdAt IS NULL THEN 1 ELSE 0 END, j.createdAt DESC")
	Page<JobApplication> findAllSortedByCreatedAt(Pageable pageable);
	
}
