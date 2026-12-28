package com.jobtracker.job_tracker;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResponseStatusException.class)
	public String handleResponseStatusException(ResponseStatusException ex)
	{
		return ex.getReason();
	}
}
