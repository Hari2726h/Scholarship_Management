package com.scholarship.scholarshipportal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import java.util.List;

import com.scholarship.scholarshipportal.dto.ApiResponse;
import com.scholarship.scholarshipportal.dto.ApplicationDTO;
import com.scholarship.scholarshipportal.service.ApplicationService;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // STUDENT: Apply
    @PostMapping("/apply/{scholarshipId}")
    public ResponseEntity<ApiResponse<ApplicationDTO>> apply(
            @PathVariable Long scholarshipId,
            Authentication authentication) {

        String username = authentication.getName();

        return ResponseEntity.ok(ApiResponse.success("Applied successfully",
                applicationService.apply(scholarshipId, username)));
    }

    // STUDENT: View My Applications
    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<ApplicationDTO>>> myApplications(Authentication authentication) {

        String username = authentication.getName();

        return ResponseEntity.ok(ApiResponse.success("Fetched successfully",
                applicationService.getMyApplications(username)));
    }

    // ADMIN: View All Applications (Read-only - for monitoring purposes)
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<Page<ApplicationDTO>>> allApplications(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success("Fetched all successfully",
                applicationService.getAllApplications(PageRequest.of(page, size))));
    }
}