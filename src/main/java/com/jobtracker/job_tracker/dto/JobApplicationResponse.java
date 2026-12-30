package com.jobtracker.job_tracker.dto;

import java.time.LocalDateTime;

public class JobApplicationResponse {
	
	private Long id;
	private String company;
	private String role;
	private String status;
	private LocalDateTime createdAt;
	
	public JobApplicationResponse(Long id, String company, String role, String status, LocalDateTime createdAt)
	{
		this.id = id;
		this.company = company;
		this.role = role;
		this.status = status;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public String getCompany() {
		return company;
	}

	public String getRole() {
		return role;
	}

	public String getStatus() {
		return status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	
}
