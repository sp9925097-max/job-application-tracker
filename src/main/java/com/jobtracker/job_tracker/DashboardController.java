package com.jobtracker.job_tracker;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class DashboardController {
	private final JobApplicationRepository repository;
	
	public DashboardController(JobApplicationRepository repository)
	{
		this.repository = repository;
	}
	
	
}
