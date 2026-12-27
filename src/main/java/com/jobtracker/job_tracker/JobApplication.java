package com.jobtracker.job_tracker;

public class JobApplication {
	
	private String company;
	private String role;
	private String status;
	
	public JobApplication(String company, String role, String status)
	{
		this.company= company;
		this.role = role;
		this.status = status;
	}
	
	public String getCompany()
	{
		return company;
	}
	
	public void setCompany(String company) 
	{
		this.company = company;
	}
	public String getRole()
	{
		return role;
	}
	public void setRole(String role) 
	{
		this.role = role;
	}

	public String getStatus()
	{
		return status;
	}

	public void setStatus(String status) 
	{
		this.status = status;
	}

	
}
