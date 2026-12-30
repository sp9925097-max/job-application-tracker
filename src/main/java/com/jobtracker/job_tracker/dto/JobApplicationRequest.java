package com.jobtracker.job_tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class JobApplicationRequest {
	
	@NotBlank(message = "Company name is required")
	@Size(min = 2, max = 50, message = "Company name must be between 2 and 50 characters")
	private String company;
	
	@NotBlank(message = "Job role is required")
	@Size(min = 2, max = 50, message = "Job role must be between 2 and 50 characters")
	private String role;
	
	@NotBlank(message = "Status is required")
	private String status;
	
	public JobApplicationRequest()
	{
	}
	
	public String getCompany()
	{
		return company;
	}
	
	public void setCompany(String company)
	{
		this.company = company;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
