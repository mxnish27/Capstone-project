package com.sutherland.lms.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sutherland.lms.entity.Login;
import com.sutherland.lms.service.LoginService;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:3000")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/add")
    public ResponseEntity<String> addUser(@RequestBody Login user) {
        loginService.addUser(user);
        return new ResponseEntity<>("User created successfully!", HttpStatus.OK);
    }

    @PostMapping("/validate")
    public ResponseEntity<?> loginValidate(@RequestBody Login user) {
        try {
            // Validate login
            Login u = loginService.userValidation(user);

            // Build response JSON with empId for frontend
            Map<String, Object> response = new HashMap<>();
            response.put("username", u.getUsername());
            response.put("role", u.getRole());
            response.put("empId", u.getEmpId());   // ✅ employee ID
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            return new ResponseEntity<>("Invalid username or password", HttpStatus.UNAUTHORIZED);
        }
    }

    @GetMapping("/logout")
    public ResponseEntity<String> logout() {
        return new ResponseEntity<>("Session invalidated", HttpStatus.OK);
    }
}
