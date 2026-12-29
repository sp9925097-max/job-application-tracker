package com.jobtracker.job_tracker;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
@Entity
public class JobApplication
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Company name is required")
	@Size(min = 2, max = 50, message = "Company name must be between 2 and 50 characters")
	private String company;
	
	@NotBlank(message = "Job role is required")
	@Size(min = 2, max = 50, message = "Job role must be between 2 and 50 characters")
	private String role;
	
	@NotBlank(message = "Application status is required")
	private String status;
	
	@Column(updatable = false)
	private LocalDateTime createdAt;
	
	public JobApplication()
	{
		this.createdAt = LocalDateTime.now();
	}
	public JobApplication(String company, String role, String status)
	{
		this.company = company;
		this.role = role;
		this.status = status;
		this.createdAt = LocalDateTime.now();
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public Long getId() {
		return id;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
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