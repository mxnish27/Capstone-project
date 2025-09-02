package com.sutherland.lms.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sutherland.lms.entity.Employee;
import com.sutherland.lms.entity.LeaveRequest;



public interface LeaveRequestRepo extends JpaRepository<LeaveRequest, Integer>{
	 
//	List<LeaveRequest> findByManagerEmpId(String managerId);
//	List<LeaveRequest> findByEmployeeEmpId(Employee employee);
//	List<LeaveRequest> findByEmployeeEmpId(String empId);
//	//List<LeaveRequest> getLeaveHistory(String empId);
//	List<LeaveRequest> getAllLeaveRequestsByEmployeeId(String empId);
	
	List<LeaveRequest> findByEmployee_EmpId(String empId);
    List<LeaveRequest> findByManagerId(String managerId);

	
	

}
