package com.jobtracker.job_tracker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApplicationController {
	
	@GetMapping("/applications")
	public JobApplication getApplication()
	{
		JobApplication application = new JobApplication("TCS", "Java Developer", "Applied");
	return application;
	}
}
