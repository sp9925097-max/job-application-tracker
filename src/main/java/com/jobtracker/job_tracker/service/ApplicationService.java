package com.jobtracker.job_tracker.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.jobtracker.job_tracker.JobApplication;
import com.jobtracker.job_tracker.JobApplicationRepository;
import com.jobtracker.job_tracker.dto.JobApplicationRequest;
import com.jobtracker.job_tracker.dto.JobApplicationResponse;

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
	
	public Map<String, Long> getDashboardStats()
	{
		Map<String, Long> stats = new LinkedHashMap<>();
		
		stats.put("totalApplications", repository.count());
		stats.put("applied", repository.countByStatusIgnoreCase("Applied"));
		stats.put("interview", repository.countByStatusIgnoreCase("Interview"));
		stats.put("selected", repository.countByStatusIgnoreCase("Selected"));
		stats.put("rejected", repository.countByStatusIgnoreCase("Rejected"));
		
		return stats;
	}
	
	public Page<JobApplication> getApplicationsWithPagination(int page, int size)
	{
		Pageable pageable = PageRequest.of(page, size);
		
		return repository.findAll(pageable);
	}
	
	public Page<JobApplication> searchApplicationsWithPagination(
			String status, int page, int size)
	{
		Pageable pageable = PageRequest.of(page, size);
		return repository.findByStatusIgnoreCase(status, pageable);
	}
	
	public Page<JobApplication> getSortedApplicationsWithPagination(int page, int size)
	{
		Pageable pageable = PageRequest.of(page, size);
		return repository.findAllSortedByCreatedAt(pageable);
	}
	public List<JobApplicationResponse> getAllApplicationsResponse()
	{
		List<JobApplication> applications = repository.findAll();
		
		List<JobApplicationResponse> response = new ArrayList<>();
		
		for(JobApplication application : applications)
		{
			JobApplicationResponse dto = new JobApplicationResponse(
					application.getId(),
					application.getCompany(),
					application.getRole(),
					application.getStatus(),
					application.getCreatedAt()
					);
			
			response.add(dto);
		}
		return response;
	}
	
	public JobApplicationResponse addApplicationUsingDTO(JobApplicationRequest request)
	{
		JobApplication application = new JobApplication();
		
		application.setCompany(request.getCompany());
		application.setRole(request.getRole());
		application.setStatus(request.getStatus());
		
		JobApplication savedApplication = repository.save(application);
		
		return new JobApplicationResponse(
				savedApplication.getId(),
				savedApplication.getCompany(),
				savedApplication.getRole(),
				savedApplication.getStatus(),
				savedApplication.getCreatedAt()
				);
	}
	
	public JobApplicationResponse updateApplicationUsingDTO(
			Long id, JobApplicationRequest request)
	{
		JobApplication application = repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Applicaton not found"));
		
		application.setCompany(request.getCompany());
		application.setRole(request.getRole());
		application.setStatus(null);
		
		JobApplication updateApplication = repository.save(application);
		
		return new JobApplicationResponse(
				updateApplication.getId(),
				updateApplication.getCompany(),
				updateApplication.getRole(),
				updateApplication.getStatus(),
				updateApplication.getCreatedAt()
				);
	}
	
	public JobApplicationResponse getApplicationByIdUsingDTO(Long id)
	{
		JobApplication application = repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Application not found"));
		
		return new JobApplicationResponse(
				application.getId(),
				application.getCompany(),
				application.getRole(),
				application.getStatus(),
				application.getCreatedAt()
				);
	}
	
	public void deleteApplicationsUsingDTO(Long id)
	{
		JobApplication application = repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Application not found"));
		
		repository.delete(application);
	}
	
	public List<JobApplicationResponse> searchApplicationsUsingDTO(String status) {

	    List<JobApplication> applications =
	            repository.findByStatusIgnoreCase(status);

	    List<JobApplicationResponse> response = new ArrayList<>();

	    for (JobApplication application : applications) {

	        JobApplicationResponse dto = new JobApplicationResponse(
	                application.getId(),
	                application.getCompany(),
	                application.getRole(),
	                application.getStatus(),
	                application.getCreatedAt()
	        );

	        response.add(dto);
	    }

	    return response;
	}
	
	public Page<JobApplicationResponse> getSortedApplicationsUsingDTO(int page, int size)
	{
		Pageable pageable = PageRequest.of(page, size);
		
		Page<JobApplication> applications = repository.findAllSortedByCreatedAt(pageable);
		
		return applications.map(application -> new JobApplicationResponse(
				application.getId(),
				application.getCompany(),
				application.getRole(),
				application.getStatus(),
				application.getCreatedAt()
				));
	}
	
	public List<JobApplication> getApplicationsSortedByDate()
	{
		return repository.findAllByOrderByCreatedAtDesc();
	}
}
