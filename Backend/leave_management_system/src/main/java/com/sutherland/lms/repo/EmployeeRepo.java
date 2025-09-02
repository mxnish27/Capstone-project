package com.sutherland.lms.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.sutherland.lms.entity.Employee;


@Repository 
public interface EmployeeRepo extends JpaRepository <Employee, String> {
    //Optional<Employee> findByEmail(String email);
    //@Query("select obj from Employee obj where obj.managerid = ?1")
    List<Employee> findByManagerId(String managerId);

	//List<Employee> getEmployeeByManager(String empId);
}
