package com.jobtracker.job_tracker;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DashboardController {
	private final JobApplicationRepository repository;
	
	public DashboardController(JobApplicationRepository repository)
	{
		this.repository = repository;
	}
	
	@GetMapping("/dashboard/stats")
	public Map<String, Long> getDashboardStatus()
	{
		
		Map<String, Long> stats = new LinkedHashMap<>();
		
		stats.put("totalApplications", repository.count());
		stats.put("applied", repository.countByStatusIgnoreCase("Applied"));
		stats.put("interview", repository.countByStatusIgnoreCase("Interview"));
		stats.put("selected", repository.countByStatusIgnoreCase("Selected"));
		stats.put("rejected", repository.countByStatusIgnoreCase("Rejected"));
		
		return stats;
	}
}
