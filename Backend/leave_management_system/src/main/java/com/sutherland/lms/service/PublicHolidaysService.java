package com.sutherland.lms.service;

import java.util.List;

//import com.sutherland.lms.dto.HolidayRequest;
import com.sutherland.lms.entity.PublicHolidays;

public interface PublicHolidaysService {
	List<PublicHolidays> getAllHolidaysList();
	PublicHolidays addHoliday(PublicHolidays holiday);
	List<PublicHolidays> viewHolidays();
	//PublicHolidays addHoliday(HolidayRequest req);

}
