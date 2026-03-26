package com.scholarship.scholarshipportal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.scholarship.scholarshipportal.dto.ApiResponse;
import com.scholarship.scholarshipportal.dto.StudentDTO;
import com.scholarship.scholarshipportal.dto.ProfileStrengthDTO;
import com.scholarship.scholarshipportal.entity.Student;
import com.scholarship.scholarshipportal.entity.User;
import com.scholarship.scholarshipportal.repository.UserRepository;
import com.scholarship.scholarshipportal.repository.StudentRepository;
import com.scholarship.scholarshipportal.service.StudentService;
import com.scholarship.scholarshipportal.service.ProfileStrengthService;

@RestController
@RequestMapping("/profile")
public class StudentController {

    private final StudentService studentService;
    private final ProfileStrengthService profileStrengthService;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;

    public StudentController(StudentService studentService, 
                           ProfileStrengthService profileStrengthService,
                           UserRepository userRepository,
                           StudentRepository studentRepository) {
        this.studentService = studentService;
        this.profileStrengthService = profileStrengthService;
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
    }

    // Create or Update Student Profile
    @PostMapping
    public ResponseEntity<ApiResponse<StudentDTO>> createOrUpdateProfile(
            @Valid @RequestBody StudentDTO student,
            Authentication authentication) {

        String username = authentication.getName();
        return ResponseEntity.ok(ApiResponse.success("Profile saved successfully",
                studentService.createOrUpdateProfile(student, username)));
    }

    // Get Student Profile
    @GetMapping
    public ResponseEntity<ApiResponse<StudentDTO>> getProfile(Authentication authentication) {

        String username = authentication.getName();
        StudentDTO dto = studentService.getProfile(username);
        if (dto == null) {
            return ResponseEntity.ok(ApiResponse.error("Profile not found"));
        }
        return ResponseEntity.ok(ApiResponse.success("Profile fetched successfully", dto));
    }

    // Get Profile Strength Analysis
    @GetMapping("/strength")
    public ResponseEntity<ApiResponse<ProfileStrengthDTO>> getProfileStrength(
            Authentication authentication) {
        
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Student student = studentRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));
        
        ProfileStrengthDTO strength = profileStrengthService.calculateProfileStrength(student);
        
        return ResponseEntity.ok(ApiResponse.success("Profile strength calculated", strength));
    }
}