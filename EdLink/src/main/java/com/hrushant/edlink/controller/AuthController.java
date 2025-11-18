package com.hrushant.edlink.controller;

import com.hrushant.edlink.dto.ApiResponse;
import com.hrushant.edlink.dto.LoginRequest;
import com.hrushant.edlink.dto.SignupRequest;
import com.hrushant.edlink.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostMapping("/teacher/signup")
    public ResponseEntity<ApiResponse> teacherSignup(@RequestBody SignupRequest request) {

        String result = authService.registerTeacher(request);

        ApiResponse response = new ApiResponse(result, null);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/student/signup")
    public ResponseEntity<ApiResponse> studentSignup(@RequestBody SignupRequest request) {

        String result = authService.registerStudent(request);

        ApiResponse response = new ApiResponse(result, null);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginRequest request) {

        String token = authService.login(request);

        if (token == null) {
            return new ResponseEntity<>(
                    new ApiResponse("Invalid credentials!", null),
                    HttpStatus.UNAUTHORIZED
            );
        }

        return new ResponseEntity<>(
                new ApiResponse("Login successful", token),
                HttpStatus.OK
        );
    }

//    @GetMapping("/test-bcrypt")
//    public String testBCrypt() {
//        return passwordEncoder.matches("admin123",
//                "$2a$10$nP77vxR4aP7rQ1QdETfsReVhQZlqlR1B5nVD4ueS6xw6jDN9NFOzW")
//                ? "MATCH" : "NOT MATCH";
//    }
//
//    @GetMapping("/gen")
//    public String generateHash() {
//        return passwordEncoder.encode("admin123");
//    }
}