package com.jobtracker.job_tracker;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.jobtracker.job_tracker.dto.JobApplicationRequest;
import com.jobtracker.job_tracker.dto.JobApplicationResponse;

import jakarta.validation.Valid;

@RestController
public class ApplicationController {
	
	private final JobApplicationRepository repository;
	
	public ApplicationController(JobApplicationRepository repository)
	{
		this.repository = repository;
	}
	
	@GetMapping("/applications")
	public List<JobApplication> getApplications()
	{
		return repository.findAll();
	}
	
	@PostMapping("/applications")
	public JobApplication addApplication(@Valid @RequestBody JobApplication application)
	{
		return repository.save(application);
	}
	
	@PutMapping("/applications/{id}")
	public JobApplication updateApplication(
			@PathVariable Long id,
			@Valid @RequestBody JobApplication updateApplication)
	{
		JobApplication existingApplication = repository.findById(id).orElseThrow(() -> new RuntimeException("Application not found"));
		
		existingApplication.setCompany(updateApplication.getCompany());
		existingApplication.setRole(updateApplication.getRole());
		existingApplication.setStatus(updateApplication.getStatus());
		
		return repository.save(existingApplication);
	}
	
	@DeleteMapping("applications/{id}")
	public String deleteApplication(@PathVariable Long id)
	{
		if(!repository.existsById(id))
		{
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Application not found with ID: " + id);
		}
		repository.deleteById(id);
		
		return "Job Application Deleted Successfully";
	}
	
	@GetMapping("/applications/{id}")
	public JobApplication getApplicationById(@PathVariable Long id)
	{
		
		return repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND,
						"Application not found with ID: " + id
						));
	}
	
	@GetMapping("/applications/search")
	public List<JobApplication> searchByStatus(
			@RequestParam String status)
	{
		return repository.findByStatusIgnoreCase(status);
	}
	
	@GetMapping("/applications/search/company")
	public List<JobApplication> searchByCompany(
			@RequestParam String company)
	{
		return repository.findByCompanyContainingIgnoreCase(company);
	}
	
	@PatchMapping("/applications/{id}/status")
	public JobApplication updateApplicationStatus(
			@PathVariable Long id,
			@RequestBody Map<String, String> request)
	{
		JobApplication application = repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND,
						"Application not found with ID: " + id));
		
		application.setStatus(request.get("status"));
		return repository.save(application);
	}
	@GetMapping("/applications/sort-by-date")
	public List<JobApplication> getApplicationsSortedByDate()
	{
		return repository.findAllByOrderByCreatedAtDesc();
	}
	
	@GetMapping("/applications/page")
	public Page<JobApplication> getApplicationsWithPagination(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size){
		Pageable pageable = PageRequest.of(page, size);
		return repository.findAll(pageable);
	}
	
	@GetMapping(value = "/applications/search", params = {"status", "page", "size"})
	public Page<JobApplication> searchApplicationsWithPagination(
			@RequestParam String status,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size){
		Pageable pageable = PageRequest.of(page, size);
		
		return repository.findByStatusIgnoreCase(status, pageable);
	}
	@GetMapping("/applications/page/sorted")
	public Page<JobApplication> getSortedApplicationsWithPagination(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size)
	{
		Pageable pageable = PageRequest.of(page, size);
		
		return repository.findAllSortedByCreatedAt(pageable);
	}
	
	@GetMapping("/applications/response")
	public List<JobApplicationResponse> getApplicationsResponse()
	{
		List<JobApplication> applications = repository.findAll();
		
		List<JobApplicationResponse> responses = new ArrayList<>();
		
		for(JobApplication application : applications)
		{
			JobApplicationResponse response = new JobApplicationResponse(
					application.getId(),
					application.getCompany(),
					application.getRole(),
					application.getStatus(),
					application.getCreatedAt());
			responses.add(response);
		}
		return responses;
	}
	
	@PostMapping("/applications/dto")
	public JobApplicationResponse createApplicationUsingDTO(
			@Valid @RequestBody JobApplicationRequest request)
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
	
	@PutMapping("/applications/dto/{id}")
	public JobApplicationResponse updateApplicationUsingDTO(
			@PathVariable Long id,
			@Valid @RequestBody JobApplicationRequest request)
	{
		JobApplication application = repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Application not found"));
		
		application.setCompany(request.getCompany());
		application.setRole(request.getRole());
		application.setStatus(request.getStatus());
		
		JobApplication updateApplication = repository.save(application);
		
		return new JobApplicationResponse(
				updateApplication.getId(),
				updateApplication.getCompany(),
				updateApplication.getRole(),
				updateApplication.getStatus(),
				updateApplication.getCreatedAt()
				);
	}
	@GetMapping("/applications/dto/{id}")
	public JobApplicationResponse getApplicationUsingDTO(
			@PathVariable Long id) {
		
		JobApplication application = repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Application not found"));
		
		return new JobApplicationResponse(
				application.getId(),
				application.getCompany(),
				application.getRole(),
				application.getStatus(),
				application.getCreatedAt());
	}
	@GetMapping("/applications/dto")
	public List<JobApplicationResponse> getAllApplicationsUsingDTO() {

	    List<JobApplication> applications = repository.findAll();

	    List<JobApplicationResponse> responses = new ArrayList<>();

	    for (JobApplication application : applications) {

	        JobApplicationResponse response = new JobApplicationResponse(
	                application.getId(),
	                application.getCompany(),
	                application.getRole(),
	                application.getStatus(),
	                application.getCreatedAt()
	        );

	        responses.add(response);
	    }

	    return responses;
	}
	
	@DeleteMapping("/applications/dto/{id}")
	public ResponseEntity<String> deleteApplicationUsingDTO(
			@PathVariable Long id){
		JobApplication application = repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Application not found"));
		repository.delete(application);
		
		return ResponseEntity.ok(
				"Job application deleted successfully. ID: " + id);
	}
	
	@GetMapping("/applications/dto/search")
	public Page<JobApplicationResponse> searchApplicationsUsingDTO(
	        @RequestParam String status,
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "5") int size) {

	    Pageable pageable = PageRequest.of(page, size);

	    Page<JobApplication> applications =
	            repository.findByStatusIgnoreCase(status, pageable);

	    return applications.map(application ->
	            new JobApplicationResponse(
	                    application.getId(),
	                    application.getCompany(),
	                    application.getRole(),
	                    application.getStatus(),
	                    application.getCreatedAt()
	            )
	    );
	}
	
	@GetMapping("/applications/dto/page/sorted")
	public Page<JobApplicationResponse> getSortedApplicationsUsingDTO(
			@RequestParam(defaultValue = "0") int page,
			 @RequestParam(defaultValue = "5") int size) {
		
		Pageable pageable = PageRequest.of(page, size);
		
		Page<JobApplication> applications = 
				repository.findAllSortedByCreatedAt(pageable);
		
		return applications.map(application ->
		new JobApplicationResponse(
				application.getId(),
				application.getCompany(),
				application.getRole(),
				application.getStatus(),
				application.getCreatedAt()
				)
		);
	}
}