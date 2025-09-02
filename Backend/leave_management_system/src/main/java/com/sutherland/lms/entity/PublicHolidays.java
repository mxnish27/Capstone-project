package com.sutherland.lms.entity;

import java.time.LocalDate;


import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
//import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
//@Table(name = "public_holidays")
public class PublicHolidays {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@SequenceGenerator(name = "public_holiday_seq",sequenceName="leave_request_seq",allocationSize = 1)
    private int Id;
	
	@Column(name = "holiday_date")
	private LocalDate date;
	
	
	@Column(name = "holiday_details", length = 255)
	private String holidayDetails ;


	public int getId() {
		return Id;
	}


	public void setId(int id) {
		Id = id;
	}


	public LocalDate getDate() {
		return date;
	}


	public void setDate(LocalDate date) {
		this.date = date;
	}


	public String getHolidayDetails() {
		return holidayDetails;
	}


	public void setHolidayDetails(String holidayDetails) {
		this.holidayDetails = holidayDetails;
	}
	

}