package com.sutherland.lms.controller;

import com.sutherland.lms.entity.Employee;
import com.sutherland.lms.entity.LeaveRequest;
import com.sutherland.lms.entity.LeaveStatus;
import com.sutherland.lms.entity.LeaveType;
import com.sutherland.lms.service.LeaveRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leave")
@CrossOrigin(origins = "http://localhost:3000")
public class LeaveRequestController {

    @Autowired
    private LeaveRequestService service;

    @PostMapping("/applyleaverequest")
    public void applyLeave(@RequestBody LeaveRequest leave) {
        service.applyLeave(leave);
    }
//    @PostMapping("/leaves/apply")
//    public LeaveRequest applyLeave(@RequestBody LeaveRequestDto dto) {
//        Employee emp = empRepo.findById(dto.getEmpId())
//                              .orElseThrow(() -> new NotFoundException("Employee not found"));
//
//        LeaveRequest leave = new LeaveRequest();
//        leave.setEmployee(emp);
//        leave.setFromDate(dto.getFromDate());
//        leave.setToDate(dto.getToDate());
//        leave.setLeaveType(LeaveType.valueOf(dto.getLeaveType()));
//
//        return service.applyLeave(leave);
//    }

    
    

    @PostMapping("/verifyleaverequest/{id}")
    public LeaveRequest verifyLeave(@PathVariable int id,
                                    @RequestParam LeaveStatus status,
                                    @RequestParam(required = false) String remarks) {
        return service.verifyLeave(id, status, remarks);
    }

    @GetMapping("/checkleaverequeststatus/{id}")
    public LeaveStatus checkStatus(@PathVariable int id) {
        return service.checkStatus(id);
    }

    @PutMapping("/cancelleave/{id}")
    public LeaveRequest cancelLeave(@PathVariable int id) {
        return service.cancelLeave(id);
    }

    @PutMapping("/withdrawleave/{id}")
    public LeaveRequest withdrawLeave(@PathVariable int id) {
        return service.withDrawLeave(id);
    }

    @GetMapping("/viewleavehistory/{empId}")
    public List<LeaveRequest> getHistory(@PathVariable String empId) {
        return service.getLeaveHistory(empId);
    }
}
