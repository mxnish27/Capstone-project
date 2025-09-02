package com.sutherland.lms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//import com.sutherland.lms.dto.HolidayRequest;
import com.sutherland.lms.entity.PublicHolidays;
import com.sutherland.lms.exception.BadRequestException;
import com.sutherland.lms.exception.NotFoundException;
import com.sutherland.lms.repo.PublicHolidaysRepo;

@Service
public class PublicHolidaysServiceImpl  implements PublicHolidaysService{
	
	
	@Autowired
	PublicHolidaysRepo repo;
	
	
	
	@Override
	public PublicHolidays addHoliday(PublicHolidays holiday) {
		if (holiday.getDate() == null) {
            throw new BadRequestException("Holiday date cannot be null");
        }
        if (holiday.getHolidayDetails() == null || holiday.getHolidayDetails().trim().isEmpty()) {
            throw new BadRequestException("Holiday details are required");
        }
		PublicHolidays addh = repo.save(holiday);
		return addh;
		
	}

    
	
	@Override
	public List<PublicHolidays> getAllHolidaysList() {
		List<PublicHolidays> holidays = repo.findAll();
		if (holidays == null || holidays.isEmpty()) {
            throw new NotFoundException("No public holidays found");
        }
		return holidays;
	}

	

	@Override
	public List<PublicHolidays> viewHolidays() {
		// TODO Auto-generated method stub
		return null;
	}

	




	

}
