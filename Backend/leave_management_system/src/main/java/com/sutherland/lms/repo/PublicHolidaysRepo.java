package com.sutherland.lms.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sutherland.lms.entity.PublicHolidays;

public interface PublicHolidaysRepo extends  JpaRepository<PublicHolidays, Integer> {

}
