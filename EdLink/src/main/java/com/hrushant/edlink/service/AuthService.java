package com.hrushant.edlink.service;

import com.hrushant.edlink.dto.LoginRequest;
import com.hrushant.edlink.dto.SignupRequest;
import com.hrushant.edlink.entities.User;
import com.hrushant.edlink.repository.UserRepository;
import com.hrushant.edlink.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String registerTeacher(SignupRequest request) {

        // check if email exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already registered!";
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("TEACHER");
        user.setStandard(null);
        user.setStatus("PENDING");

        userRepository.save(user);

        return "Teacher registration request submitted!";
    }

    public String registerStudent(SignupRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already registered!";
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("STUDENT");
        user.setStandard(request.getStandard());
        user.setStatus("APPROVED");

        userRepository.save(user);

        return "Student registered successfully!";
    }

    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (user == null) {
            return null;
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return null;
        }

        if (user.getRole().equals("TEACHER") && !user.getStatus().equals("APPROVED")) {
            return null;
        }

        return jwtUtil.generateToken(user.getEmail(), user.getRole());
    }

}
