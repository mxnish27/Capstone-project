package com.sutherland.lms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
//import jakarta.persistence.Table;

@Entity
//@Table(name = "Employee")
public class Employee {
	@Id
	@Column(length = 9)
	private String empId;
	
	@Column(length = 10)
	private String firstName;
	
	@Column(length = 20)
	private String lastName;
	
	@Column(length = 20)
	private String job ;
	
	@Column(length = 10)
	private String mobile;
	
	@Column(length = 30)
	private String email;
	
	@Column(length = 9)
	private String managerId;


	public String getEmpId() {
		return empId;
	}


	public String getFirstName() {
		return firstName;
	}


	public String getLastName() {
		return lastName;
	}


	public String getJob() {
		return job;
	}


	public String getMobile() {
		return mobile;
	}


	public String getEmail() {
		return email;
	}


	public String getManagerId() {
		return managerId;
	}


	public void setEmpId(String empId) {
		this.empId = empId;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	public void setJob(String job) {
		this.job = job;
	}


	public void setMobile(String mobile) {
		this.mobile = mobile;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public void setManagerId(String managerId) {
		this.managerId = managerId;
	}
	


	
}
	
	

	
	
	
	

