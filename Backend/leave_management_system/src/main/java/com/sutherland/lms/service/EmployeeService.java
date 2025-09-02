package com.sutherland.lms.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.sutherland.lms.dto.EmployeeDto;
//import com.sutherland.lms.dto.EmployeeDto;
import com.sutherland.lms.entity.Employee;

public interface EmployeeService {
//	ResponseEntity<Employee>  getEmployeeById(String empId);
//	Employee addEmployee(Employee emp);
//	List<Employee> getAllEmployee();
//	List<Employee> getEmployeeByManager(String empId);
	ResponseEntity<Employee> getEmployeeById(String empId);
	void addEmployee(EmployeeDto emp);
	List<Employee> getAllEmployee();
	List<Employee> getEmployeeByManager(String empId);

}
