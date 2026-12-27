package com.jobtracker.job_tracker;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApplicationController {

    @GetMapping("/applications")
    public List<JobApplication> getApplications() {
        List<JobApplication> applications = Arrays.asList(
            new JobApplication("TCS", "Java Developer", "Applied"),
            new JobApplication("Infosys", "Spring Boot Developer", "Interview"),
            new JobApplication("Wipro", "Full Stack Developer", "Selected")
        );

        return applications;
    }
}