
package com.sutherland.lms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sutherland.lms.entity.Login;
import com.sutherland.lms.repo.LoginRepo;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginRepo loginRepo;

    @Override
    public void addUser(Login user) {
        loginRepo.save(user);
    }

    @Override
    public Login userValidation(Login user) {
        Login u = loginRepo.findByUsername(user.getUsername());
        if (u != null && u.getPassword().equals(user.getPassword())) {
            return u;
        }
        throw new RuntimeException("Invalid username or password");
    }

	
}
