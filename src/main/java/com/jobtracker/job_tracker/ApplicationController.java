package com.jobtracker.job_tracker;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jobtracker.job_tracker.dto.JobApplicationRequest;
import com.jobtracker.job_tracker.dto.JobApplicationResponse;
import com.jobtracker.job_tracker.service.ApplicationService;

import jakarta.validation.Valid;

@RestController
public class ApplicationController {
	
	
	private final ApplicationService applicationService;
	
	public ApplicationController(JobApplicationRepository repository,
			ApplicationService applicationService)
	{
		
		this.applicationService = applicationService;
	}
	
	@GetMapping("/applications")
	public List<JobApplication> getApplications()
	{
		return applicationService.getAllapplications();
	}
	
	@PostMapping("/applications")
	public JobApplication addApplication(@Valid @RequestBody JobApplication application)
	{
		return applicationService.addApplication(application);
	}
	
	@PutMapping("/applications/{id}")
	public JobApplication updateApplication(
			@PathVariable Long id,
			@Valid @RequestBody JobApplication updateApplication)
	{
		return applicationService.updateApplication(id, updateApplication);
	}
	
	@DeleteMapping("/applications/{id}")
	public String deleteApplication(@PathVariable Long id)
	{
		applicationService.deleteApplication(id);
		
		return "Job Application Deleted Successfully";
	}
	
	@GetMapping("/applications/{id}")
	public JobApplication getApplicationById(@PathVariable Long id)
	{
		
		return applicationService.getApplicationById(id);
	}
	
	@GetMapping("/applications/search")
	public List<JobApplication> searchByStatus(
			@RequestParam String status)
	{
		return applicationService.searchByStatus(status);
	}
	
	@GetMapping("/applications/search/company")
	public List<JobApplication> searchByCompany(
			@RequestParam String company)
	{
		return applicationService.searchByCompany(company);
	}
	
	@PatchMapping("/applications/{id}/status")
	public JobApplication updateApplicationStatus(
			@PathVariable Long id,
			@RequestBody Map<String, String> request)
	{
		String status = request.get("status");
		return applicationService.updateApplicationStatus(id, status);
	}
	@GetMapping("/applications/sort-by-date")
	public List<JobApplication> getApplicationsSortedByDate()
	{
		return applicationService.getApplicationsSortedByDate();
	}
	
	@GetMapping("/applications/page")
	public Page<JobApplication> getApplicationsWithPagination(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size){
		
		return applicationService.getApplicationsWithPagination(page, size);
	}
	
	@GetMapping(value = "/applications/search", params = {"status", "page", "size"})
	public Page<JobApplication> searchApplicationsWithPagination(
			@RequestParam String status,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size){
		return applicationService.searchApplicationsWithPagination(status, page, size);
	}
	@GetMapping("/applications/page/sorted")
	public Page<JobApplication> getSortedApplicationsWithPagination(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size)
	{
		return applicationService.getSortedApplicationsWithPagination(page, size);
	}
	
	@GetMapping("/applications/response")
	public List<JobApplicationResponse> getApplicationsResponse()
	{
		return applicationService.getAllApplicationsResponse();
	}
	
	@PostMapping("/applications/dto")
	public JobApplicationResponse createApplicationUsingDTO(
			@Valid @RequestBody JobApplicationRequest request)
	{
		return applicationService.addApplicationUsingDTO(request);
	}
	
	@PutMapping("/applications/dto/{id}")
	public JobApplicationResponse updateApplicationUsingDTO(
			@PathVariable Long id,
			@Valid @RequestBody JobApplicationRequest request)
	{
		return applicationService.updateApplicationUsingDTO(id, request);
	}
	@GetMapping("/applications/dto/{id}")
	public JobApplicationResponse getApplicationUsingDTO(
			@PathVariable Long id) {
		return applicationService.getApplicationByIdUsingDTO(id);
	}
	@GetMapping("/applications/dto")
	public List<JobApplicationResponse> getAllApplicationsUsingDTO() {

	    return applicationService.getAllApplicationsResponse();
	}
	
	@DeleteMapping("/applications/dto/{id}")
	public String deleteApplicationUsingDTO(
			@PathVariable Long id){
		applicationService.deleteApplicationsUsingDTO(id);
		
		return "Job Application Deleted Successfully";
	}
	
	@GetMapping("/applications/dto/search")
	public List<JobApplicationResponse> searchApplicationsUsingDTO(
	        @RequestParam String status) {

	    return applicationService.searchApplicationsUsingDTO(status);
	}
	
	@GetMapping("/applications/dto/page/sorted")
	public Page<JobApplicationResponse> getSortedApplicationsUsingDTO(
			@RequestParam(defaultValue = "0") int page,
			 @RequestParam(defaultValue = "5") int size) {
		
		return applicationService.getSortedApplicationsUsingDTO(page, size);
	}
	
	@GetMapping("/service-test")
	public String testService()
	{
		return applicationService.testService();
	}
	
	@GetMapping("/dashboard/stats")
	public Map<String, Long> getDashboardStats() {

	    return applicationService.getDashboardStats();
	}
}