package com.example.employee.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class LoginController {

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestParam("username") String username,
            @RequestParam("password") String password) {	

        if ("admin".equals(username) && "admin".equals(password)) {
            return ResponseEntity.ok("LOGIN_SUCCESS");
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("INVALID_CREDENTIALS");
    }
}