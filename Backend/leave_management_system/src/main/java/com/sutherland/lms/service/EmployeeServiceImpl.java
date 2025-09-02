package com.sutherland.lms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sutherland.lms.dto.EmployeeDto;
import com.sutherland.lms.entity.Employee;
import com.sutherland.lms.exception.EmailVerificationException;

import com.sutherland.lms.exception.NotFoundException;
import com.sutherland.lms.exception.UserNotFoundException;
import com.sutherland.lms.repo.EmployeeRepo;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo repo;

    @Override
    public ResponseEntity<Employee> getEmployeeById(String empId) {
        Optional<Employee> emp = repo.findById(empId);
        if (emp.isEmpty()) throw new EmployeeNotFoundException("Employee with this ID does not exist...");
        return new ResponseEntity<>(emp.get(), HttpStatus.OK);
    }

    @Override
    public void addEmployee(EmployeeDto dto) {
        if (dto.getEmpId() == null || !dto.getEmpId().startsWith("SUTH25") || dto.getEmpId().length() > 9) {
            throw new EmployeeNotFoundException("Employee ID must start with SUTH25 and be max 9 characters");
        }

        if (dto.getEmail() == null || !dto.getEmail().toLowerCase().endsWith("@sutherlandglobal.com")) {
            throw new EmailVerificationException("Only company emails (@sutherlandglobal.com) are allowed");
        }

        Employee employee = new Employee();
        employee.setEmpId(dto.getEmpId());
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setJob(dto.getJob());
        employee.setEmail(dto.getEmail());
        employee.setMobile(dto.getMobile());

        if ("MANAGER".equalsIgnoreCase(dto.getJob())) {
            employee.setManagerId(null);
        } else {
            if (dto.getManagerId() == null) {
                throw new NotFoundException("Employee must have a manager unless they are Manager role");
            }
            repo.findById(dto.getManagerId())
                .orElseThrow(() -> new NotFoundException("Manager not found..."));
            employee.setManagerId(dto.getManagerId());
        }

        repo.save(employee);
    }


    @Override
    public List<Employee> getAllEmployee() {
        return repo.findAll();
    }

    @Override
    public List<Employee> getEmployeeByManager(String managerId) {
        return repo.findByManagerId(managerId);
    }
}