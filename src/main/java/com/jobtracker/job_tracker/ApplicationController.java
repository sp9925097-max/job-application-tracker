package com.jobtracker.job_tracker;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApplicationController {
	
	private List<JobApplication> applications = new ArrayList<>();
	
	public ApplicationController()
	{
		applications.add(
				new JobApplication("Google", "Java Developer", "Applied"));
		
		applications.add(
				new JobApplication("Amazon", "Backend Developer", "Interview"));
		
		applications.add(
				new JobApplication("Infosys", "Software Engineer", "Selected"));
	}
	
	@GetMapping("/applications")
	public List<JobApplication> getApplications()
	{
		return applications;
	}
	
	@PostMapping("/applications")
	public String addApplication(@RequestBody JobApplication application)
	{
		applications.add(application);
		
		return "Job Application Added Successfully!";
	}
}