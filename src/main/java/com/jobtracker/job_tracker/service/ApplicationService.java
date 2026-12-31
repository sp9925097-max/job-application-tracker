package com.jobtracker.job_tracker.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.jobtracker.job_tracker.JobApplication;
import com.jobtracker.job_tracker.JobApplicationRepository;

@Service
public class ApplicationService {
	
	private final JobApplicationRepository repository;
	
	public ApplicationService(JobApplicationRepository repository)
	{
		this.repository = repository;
	}
	
	public List<JobApplication> getAllapplications()
	{
		return repository.findAll();
	}
	
	public String testService()
	{
		return "Application Service is working!";
	}
	
	public JobApplication addApplication(JobApplication application)
	{
		return repository.save(application);
	}
	
	public JobApplication updateApplication(
			Long id, JobApplication updateApplication)
	{
		JobApplication existingApplication = repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Application not found"));
		
		existingApplication.setCompany(updateApplication.getCompany());
		existingApplication.setRole(updateApplication.getRole());
		existingApplication.setStatus(updateApplication.getStatus());
		
		return repository.save(existingApplication);
	}
	
	public void deleteApplication(Long id)
	{
		JobApplication application = repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Applications not found"));
		repository.delete(application);
	}
	
	public JobApplication getApplicationById(Long id)
	{
		return repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Application not found"));
	}
	
	public JobApplication updateApplicationStatus(Long id, String status)
	{
		JobApplication application = repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Application not found"));
		
		application.setStatus(status);
		return repository.save(application);
	}
	
	public List<JobApplication> searchByStatus(String status)
	{
		return repository.findByStatusIgnoreCase(status);
	}
	
	public List<JobApplication> searchByCompany(String company)
	{
		return repository.findByCompanyContainingIgnoreCase(company);
	}
}
