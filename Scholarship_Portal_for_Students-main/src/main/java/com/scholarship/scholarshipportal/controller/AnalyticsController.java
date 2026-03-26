package com.scholarship.scholarshipportal.controller;

import com.scholarship.scholarshipportal.dto.AnalyticsDTO;
import com.scholarship.scholarshipportal.dto.ApiResponse;
import com.scholarship.scholarshipportal.service.AnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for admin analytics and insights
 */
@RestController
@RequestMapping("/admin/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    /**
     * Get comprehensive analytics for admin dashboard
     */
    @GetMapping
    public ResponseEntity<ApiResponse<AnalyticsDTO>> getAnalytics() {
        AnalyticsDTO analytics = analyticsService.getAnalytics();
        return ResponseEntity.ok(ApiResponse.success("Analytics retrieved successfully", analytics));
    }
}
