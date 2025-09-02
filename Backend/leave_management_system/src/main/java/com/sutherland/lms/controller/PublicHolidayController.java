package com.sutherland.lms.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.sutherland.lms.entity.PublicHolidays;
import com.sutherland.lms.service.PublicHolidaysService;


@RestController
@RequestMapping("/holiday")
@CrossOrigin(origins = "http://localhost:3000")
public class PublicHolidayController {
	
	private final PublicHolidaysService holidayService;

    public PublicHolidayController(PublicHolidaysService holidayService) {
        this.holidayService = holidayService;
    }
    
    @PostMapping("/addholidaydetails")
    public PublicHolidays addHoliday(@RequestBody PublicHolidays req) {
        return holidayService.addHoliday(req);
    }

    @GetMapping("/viewholidaylist")
    public List<PublicHolidays> viewAll() {
        return holidayService.viewHolidays();
    }
    


}
