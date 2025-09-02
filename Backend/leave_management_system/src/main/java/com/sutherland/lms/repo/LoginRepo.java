package com.sutherland.lms.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sutherland.lms.entity.Login;


@Repository
public interface LoginRepo extends JpaRepository<Login, Integer	>{
	
	//Optional<Login> findByUsernameAndPassword(String username,String password);

	Login findByUsername(String username);
}

