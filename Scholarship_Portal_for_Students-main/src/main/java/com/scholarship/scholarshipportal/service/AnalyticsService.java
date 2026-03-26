package com.scholarship.scholarshipportal.service;

import com.scholarship.scholarshipportal.dto.AnalyticsDTO;
import com.scholarship.scholarshipportal.entity.Application.Status;
import com.scholarship.scholarshipportal.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service for generating admin analytics and insights
 */
@Service
public class AnalyticsService {

    private static final Logger logger = LoggerFactory.getLogger(AnalyticsService.class);

    private final UserRepository userRepository;
    private final ScholarshipRepository scholarshipRepository;
    private final ApplicationRepository applicationRepository;

    public AnalyticsService(UserRepository userRepository, 
                           ScholarshipRepository scholarshipRepository,
                           ApplicationRepository applicationRepository) {
        this.userRepository = userRepository;
        this.scholarshipRepository = scholarshipRepository;
        this.applicationRepository = applicationRepository;
    }

    /**
     * Generate comprehensive analytics for admin dashboard
     */
    public AnalyticsDTO getAnalytics() {
        logger.info("Generating analytics data...");

        AnalyticsDTO analytics = new AnalyticsDTO();

        // User statistics
        long totalUsers = userRepository.count();
        long totalStudents = userRepository.countByRole("ROLE_STUDENT");
        long totalAdmins = userRepository.countByRole("ROLE_ADMIN");
        long totalColleges = userRepository.countByRole("ROLE_COLLEGE");

        analytics.setTotalUsers(totalUsers);
        analytics.setTotalStudents(totalStudents);
        analytics.setTotalAdmins(totalAdmins);
        analytics.setTotalColleges(totalColleges);

        // Scholarship statistics
        long totalScholarships = scholarshipRepository.count();
        long activeScholarships = scholarshipRepository.countByIsDeletedFalseAndIsActiveTrue();

        analytics.setTotalScholarships(totalScholarships);
        analytics.setActiveScholarships(activeScholarships);

        // Application statistics
        long totalApplications = applicationRepository.count();
        long pendingApplications = applicationRepository.countByStatus(Status.PENDING);
        long approvedApplications = applicationRepository.countByStatus(Status.APPROVED);
        long rejectedApplications = applicationRepository.countByStatus(Status.REJECTED);

        analytics.setTotalApplications(totalApplications);
        analytics.setPendingApplications(pendingApplications);
        analytics.setApprovedApplications(approvedApplications);
        analytics.setRejectedApplications(rejectedApplications);

        // Approval rate calculation
        double approvalRate = 0.0;
        long reviewedApplications = approvedApplications + rejectedApplications;
        if (reviewedApplications > 0) {
            approvalRate = (double) approvedApplications / reviewedApplications * 100;
        }
        analytics.setApprovalRate(Math.round(approvalRate * 100.0) / 100.0);

        // Applications per scholarship (top 10)
        Map<String, Long> appsPerScholarship = applicationRepository.findAll().stream()
                .collect(Collectors.groupingBy(
                        app -> app.getScholarship().getTitle(),
                        Collectors.counting()
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(10)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        analytics.setApplicationsPerScholarship(appsPerScholarship);

        // Monthly trends (last 6 months)
        Map<String, Long> monthlyTrends = getMonthlyTrends();
        analytics.setMonthlyApplicationTrends(monthlyTrends);

        // Category distribution
        Map<String, Long> categoryDist = scholarshipRepository.findAll().stream()
                .filter(s -> s.getCategory() != null && !s.getCategory().isEmpty())
                .collect(Collectors.groupingBy(
                        s -> s.getCategory(),
                        Collectors.counting()
                ));
        analytics.setCategoryDistribution(categoryDist);

        logger.info("Analytics generated successfully");
        return analytics;
    }

    /**
     * Get monthly application trends for last 6 months
     */
    private Map<String, Long> getMonthlyTrends() {
        Map<String, Long> trends = new LinkedHashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM-yyyy");
        
        LocalDate now = LocalDate.now();
        for (int i = 5; i >= 0; i--) {
            LocalDate month = now.minusMonths(i);
            String monthKey = month.format(formatter);
            
            long count = applicationRepository.findAll().stream()
                    .filter(app -> app.getAppliedDate() != null)
                    .filter(app -> {
                        LocalDate appDate = app.getAppliedDate();
                        return appDate.getYear() == month.getYear() && 
                               appDate.getMonth() == month.getMonth();
                    })
                    .count();
            
            trends.put(monthKey, count);
        }
        
        return trends;
    }
}
