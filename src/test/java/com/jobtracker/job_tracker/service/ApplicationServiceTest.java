package com.jobtracker.job_tracker.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import com.jobtracker.job_tracker.JobApplication;
import com.jobtracker.job_tracker.JobApplicationRepository;

@ExtendWith(MockitoExtension.class)
class ApplicationServiceTest {
	
	@Mock
	private JobApplicationRepository repository;
	
	@InjectMocks
	private ApplicationService applicationService;
	
	@Test
	void testGetAllApplications()
	{
		JobApplication application = mock(JobApplication.class);
		
		when(repository.findAll())
		.thenReturn(List.of(application));
		
		List<JobApplication> result = applicationService.getAllapplications();
		
		assertThat(result).hasSize(1);
		
		verify(repository, times(1)).findAll();
	}
	
	@Test
	void testGetApplicationsWhenEmpty()
	{
		when(repository.findAll())
		.thenReturn(List.of());
		
		List<JobApplication> result = applicationService.getAllapplications();
		
		assertThat(result).isEmpty();
		
		verify(repository, times(1)).findAll();
	}
	
	@Test
	void testGetApplicationById()
	{
		Long id = 1L;
		JobApplication application = mock(JobApplication.class);
		
		when(repository.findById(id))
		.thenReturn(java.util.Optional.of(application));
		
		JobApplication result = applicationService.getApplicationById(id);
		
		assertThat(result).isNotNull();
		verify(repository, times(1)).findById(id);
	}
	
	@Test
	void testGetApplicationByIdNotFound()
	{
		Long id = 999L;
		
		when(repository.findById(id))
		.thenReturn(java.util.Optional.empty());
		
		org.assertj.core.api.Assertions.assertThatThrownBy(
				() -> applicationService.getApplicationById(id))
		.isInstanceOf(org.springframework.web.server.ResponseStatusException.class);
		
		verify(repository, times(1)).findById(id);
	}
	
	@Test
	void testAddApplication()
	{
		JobApplication application = new JobApplication();
		
		application.setCompany("Google");
		application.setRole("Java Developer");
		application.setStatus("Applied");
		
		when(repository.save(application))
		.thenReturn(application);
		
		JobApplication result = applicationService.addApplication(application);
		
		assertThat(result).isNotNull();
		assertThat(result.getCompany()).isEqualTo("Google");
		assertThat(result.getRole()).isEqualTo("Java Developer");
		assertThat(result.getStatus()).isEqualTo("Applied");
		
		verify(repository, times(1)).save(application);
	}
	
	@Test
	void testUpdateApplication() {

	    Long id = 1L;

	    JobApplication existingApplication = new JobApplication();
	    existingApplication.setCompany("Google");
	    existingApplication.setRole("Java Developer");
	    existingApplication.setStatus("Applied");

	    JobApplication updatedApplication = new JobApplication();
	    updatedApplication.setCompany("Amazon");
	    updatedApplication.setRole("Backend Developer");
	    updatedApplication.setStatus("Interview");

	    when(repository.findById(id))
	            .thenReturn(java.util.Optional.of(existingApplication));

	    when(repository.save(existingApplication))
	            .thenReturn(existingApplication);

	    JobApplication result =
	            applicationService.updateApplication(id, updatedApplication);

	    assertThat(result.getCompany()).isEqualTo("Amazon");
	    assertThat(result.getRole()).isEqualTo("Backend Developer");
	    assertThat(result.getStatus()).isEqualTo("Interview");

	    verify(repository, times(1)).findById(id);
	    verify(repository, times(1)).save(existingApplication);
	}
	
	@Test
	void testDeleteApplication()
	{
		Long id = 1L;
		
		JobApplication application = new JobApplication();
		
		when(repository.findById(id))
		.thenReturn(java.util.Optional.of(application));
		
		applicationService.deleteApplication(id);
		
		verify(repository, times(1)).findById(id);
		verify(repository, times(1)).delete(application);
	}
	
	@Test
	void testSearchByStatus()
	{
		String status = "Applied";
		
		JobApplication application = new JobApplication();
		application.setCompany("Google");
		application.setRole("Java Developer");
		application.setStatus("Applied");
		
		when(repository.findByStatusIgnoreCase(status))
		.thenReturn(List.of(application));
		
		List<JobApplication> result = applicationService.searchByStatus(status);
		
		assertThat(result).hasSize(1);
		assertThat(result.get(0).getStatus()).isEqualTo("Applied");
		
		verify(repository, times(1))
		.findByStatusIgnoreCase(status);
	}
	
	@Test
	void testSearchByCompany() {

	    String company = "Google";

	    JobApplication application = new JobApplication();
	    application.setCompany("Google");
	    application.setRole("Java Developer");
	    application.setStatus("Applied");

	    when(repository.findByCompanyContainingIgnoreCase(company))
	            .thenReturn(List.of(application));

	    List<JobApplication> result =
	            applicationService.searchByCompany(company);

	    assertThat(result).hasSize(1);
	    assertThat(result.get(0).getCompany()).isEqualTo("Google");

	    verify(repository, times(1))
	            .findByCompanyContainingIgnoreCase(company);
	}
	
	@Test
	void testUpdateApplicationStatus() {

	    Long id = 1L;

	    JobApplication application = new JobApplication();
	    application.setCompany("Google");
	    application.setRole("Java Developer");
	    application.setStatus("Applied");

	    when(repository.findById(id))
	            .thenReturn(java.util.Optional.of(application));

	    when(repository.save(application))
	            .thenReturn(application);

	    JobApplication result =
	            applicationService.updateApplicationStatus(id, "Interview");

	    assertThat(result.getStatus()).isEqualTo("Interview");

	    verify(repository, times(1)).findById(id);
	    verify(repository, times(1)).save(application);
	}
	
	@Test
	void testGetDashboardStats()
	{
		when(repository.count()).thenReturn(10L);
		when(repository.countByStatusIgnoreCase("Applied")).thenReturn(4L);
		when(repository.countByStatusIgnoreCase("Interview")).thenReturn(3L);
		when(repository.countByStatusIgnoreCase("Selected")).thenReturn(2L);
		when(repository.countByStatusIgnoreCase("Rejected")).thenReturn(1L);
		
		Map<String, Long> result = applicationService.getDashboardStats();
		
		assertThat(result.get("totalApplications")).isEqualTo(10L);
		assertThat(result.get("applied")).isEqualTo(4L);
		assertThat(result.get("interview")).isEqualTo(3L);
		assertThat(result.get("selected")).isEqualTo(2L);
		assertThat(result.get("rejected")).isEqualTo(1L);
		
		verify(repository, times(1)).count();
	}
	
	@Test
	void testGetApplicationsWithPagination()
	{
		JobApplication application = new JobApplication();
		application.setCompany("Google");
		application.setRole("Java Developer");
		application.setStatus("Applied");
		
		PageRequest pageable = PageRequest.of(0, 2);
		
		Page<JobApplication> page = new PageImpl<>(List.of(application), pageable, 1);
		
		when(repository.findAll(pageable)).thenReturn(page);
		
		Page<JobApplication> result = applicationService.getApplicationsWithPagination(0, 2);
		
		assertThat(result.getContent()).hasSize(1);
		assertThat(result.getTotalElements()).isEqualTo(1);
		assertThat(result.getNumber()).isEqualTo(0);
		
		verify(repository, times(1)).findAll(pageable);
	}
}
