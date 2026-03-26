package com.scholarship.scholarshipportal.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.scholarship.scholarshipportal.dto.ApiResponse;
import com.scholarship.scholarshipportal.dto.CollegeDashboardDTO;
import com.scholarship.scholarshipportal.dto.CollegeEligibilityResultDTO;
import com.scholarship.scholarshipportal.dto.CollegeStudentInsightDTO;
import com.scholarship.scholarshipportal.dto.CollegeStudentNotificationGroupDTO;
import com.scholarship.scholarshipportal.dto.CollegeUploadResultDTO;
import com.scholarship.scholarshipportal.dto.StudentDTO;
import com.scholarship.scholarshipportal.service.StudentService;

@RestController
@RequestMapping("/college")
public class CollegeManagementController {

    private final StudentService studentService;

    public CollegeManagementController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<CollegeDashboardDTO>> getDashboard(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(ApiResponse.success(
                "College dashboard fetched successfully",
                studentService.getCollegeDashboardStats(username)));
    }

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<List<StudentDTO>>> getManagedStudents(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(ApiResponse.success(
                "Managed students fetched successfully",
                studentService.getManagedStudents(username)));
    }

    @GetMapping("/students/{id}/insights")
    public ResponseEntity<ApiResponse<CollegeStudentInsightDTO>> getManagedStudentInsights(@PathVariable Long id,
                                                                                            Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(ApiResponse.success(
                "Managed student insights fetched successfully",
                studentService.getManagedStudentInsights(id, username)));
    }

        @GetMapping("/notifications/grouped")
        public ResponseEntity<ApiResponse<List<CollegeStudentNotificationGroupDTO>>> getGroupedNotifications(Authentication authentication) {
                String username = authentication.getName();
                return ResponseEntity.ok(ApiResponse.success(
                                "Grouped college notifications fetched successfully",
                                studentService.getCollegeNotificationsGroupedByStudent(username)));
        }

    @PostMapping("/students")
    public ResponseEntity<ApiResponse<StudentDTO>> addManagedStudent(@Valid @RequestBody StudentDTO studentDTO,
                                                                     Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(ApiResponse.success(
                "Student added successfully",
                studentService.createOrUpdateManagedStudent(studentDTO, username)));
    }

    @PostMapping("/students/upload")
    public ResponseEntity<ApiResponse<CollegeUploadResultDTO>> uploadStudents(@RequestParam("file") MultipartFile file,
                                                                               Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(ApiResponse.success(
                "Student CSV uploaded successfully",
                studentService.uploadManagedStudentsFromCsv(file, username)));
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<ApiResponse<StudentDTO>> updateManagedStudent(@PathVariable Long id,
                                                                        @Valid @RequestBody StudentDTO studentDTO,
                                                                        Authentication authentication) {
        studentDTO.setId(id);
        String username = authentication.getName();
        return ResponseEntity.ok(ApiResponse.success(
                "Student updated successfully",
                studentService.createOrUpdateManagedStudent(studentDTO, username)));
    }

    @PostMapping("/students/{id}/notify-eligible")
    public ResponseEntity<ApiResponse<CollegeEligibilityResultDTO>> notifyEligibleForStudent(@PathVariable Long id,
                                                                                              Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(ApiResponse.success(
                "Eligibility notifications triggered",
                studentService.notifyEligibleScholarshipsForManagedStudent(id, username)));
    }

    @PostMapping("/students/notify-eligible-all")
    public ResponseEntity<ApiResponse<List<CollegeEligibilityResultDTO>>> notifyEligibleForAll(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(ApiResponse.success(
                "Eligibility notifications triggered for all managed students",
                studentService.notifyEligibleScholarshipsForAllManagedStudents(username)));
    }
}
