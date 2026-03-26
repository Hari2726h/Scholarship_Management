package com.scholarship.scholarshipportal.service;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.scholarship.scholarshipportal.dto.ApplicationDTO;
import com.scholarship.scholarshipportal.entity.Application;
import com.scholarship.scholarshipportal.entity.ApplicationStatusHistory;
import com.scholarship.scholarshipportal.entity.Notification;
import com.scholarship.scholarshipportal.entity.Scholarship;
import com.scholarship.scholarshipportal.entity.Student;
import com.scholarship.scholarshipportal.entity.User;
import com.scholarship.scholarshipportal.entity.Application.Status;
import com.scholarship.scholarshipportal.exception.DuplicateResourceException;
import com.scholarship.scholarshipportal.exception.ResourceNotFoundException;
import com.scholarship.scholarshipportal.repository.ApplicationRepository;
import com.scholarship.scholarshipportal.repository.ApplicationStatusHistoryRepository;
import com.scholarship.scholarshipportal.repository.NotificationRepository;
import com.scholarship.scholarshipportal.repository.ScholarshipRepository;
import com.scholarship.scholarshipportal.repository.StudentRepository;
import com.scholarship.scholarshipportal.repository.UserRepository;
import com.scholarship.scholarshipportal.util.DtoMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.stream.Collectors;

/**
 * Enhanced Application Service with history tracking, email notifications and audit logging
 */
@Service
public class ApplicationService {

        private static final Logger logger = LoggerFactory.getLogger(ApplicationService.class);

        private final ApplicationRepository applicationRepository;
        private final ApplicationStatusHistoryRepository historyRepository;
        private final ScholarshipRepository scholarshipRepository;
        private final StudentRepository studentRepository;
        private final UserRepository userRepository;
        private final NotificationRepository notificationRepository;
        private final EmailService emailService;
        private final AuditService auditService;

        public ApplicationService(ApplicationRepository applicationRepository,
                        ApplicationStatusHistoryRepository historyRepository,
                        ScholarshipRepository scholarshipRepository,
                        StudentRepository studentRepository,
                        UserRepository userRepository,
                        NotificationRepository notificationRepository,
                        EmailService emailService,
                        AuditService auditService) {
                this.applicationRepository = applicationRepository;
                this.historyRepository = historyRepository;
                this.scholarshipRepository = scholarshipRepository;
                this.studentRepository = studentRepository;
                this.userRepository = userRepository;
                this.notificationRepository = notificationRepository;
                this.emailService = emailService;
                this.auditService = auditService;
        }

        /**
         * Apply for scholarship with enhanced validation
         */
        @Transactional
        public ApplicationDTO apply(Long scholarshipId, String username) {
                logger.info("Application submission attempt - Scholarship ID: {}, User: {}", scholarshipId, username);

                User user = userRepository.findByUsername(username)
                                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

                Student student = studentRepository.findByUser(user)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Student profile not found. Please complete your profile first."));

                Scholarship scholarship = scholarshipRepository.findById(scholarshipId)
                                .orElseThrow(() -> new ResourceNotFoundException("Scholarship not found"));

                // Check if already applied
                if (applicationRepository.existsByStudentAndScholarship(student, scholarship)) {
                        logger.warn("Duplicate application attempt - User: {}, Scholarship: {}", 
                                   username, scholarship.getTitle());
                        throw new DuplicateResourceException("You have already applied for this scholarship");
                }

                // Validate deadline
                if (scholarship.getDeadline().isBefore(LocalDate.now())) {
                        logger.warn("Application to expired scholarship - User: {}, Scholarship: {}", 
                                   username, scholarship.getTitle());
                        throw new IllegalArgumentException("Scholarship deadline has passed");
                }

                // Validate active status
                if (scholarship.getIsDeleted() || !scholarship.getIsActive()) {
                        throw new IllegalArgumentException("This scholarship is no longer available");
                }

                Application application = new Application();
                application.setStudent(student);
                application.setScholarship(scholarship);
                application.setStatus(Status.PENDING);
                application.setAppliedDate(LocalDate.now());

                Application saved = applicationRepository.save(application);

                // Track status history
                ApplicationStatusHistory history = new ApplicationStatusHistory(
                    saved, null, Status.PENDING, username, "Application submitted"
                );
                historyRepository.save(history);

                // Generate notification for application submission
                Notification notification = new Notification();
                notification.setUser(saved.getStudent().getUser());
                notification.setMessage("Your application for " + scholarship.getTitle() + 
                                       " has been submitted successfully.");
                notification.setNotificationType(Notification.NotificationType.APPLICATION_SUBMITTED);
                notification.setScholarshipId(scholarship.getId());
                notification.setActionLink(scholarship.getApplicationLink());
                notificationRepository.save(notification);

                // Log audit
                auditService.logAction("APPLY", username, "APPLICATION", saved.getId(),
                        "Applied for scholarship: " + scholarship.getTitle());

                logger.info("Application submitted successfully - ID: {}, User: {}, Scholarship: {}", 
                           saved.getId(), username, scholarship.getTitle());

                return DtoMapper.mapToApplicationDTO(saved);
        }

        public List<ApplicationDTO> getMyApplications(String username) {
                logger.debug("Fetching applications for user: {}", username);

                User user = userRepository.findByUsername(username)
                                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

                Student student = studentRepository.findByUser(user)
                                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found"));

                return applicationRepository.findByStudent(student).stream()
                                .map(DtoMapper::mapToApplicationDTO)
                                .collect(Collectors.toList());
        }

        public Page<ApplicationDTO> getAllApplications(Pageable pageable) {
                logger.debug("Fetching all applications, page: {}", pageable.getPageNumber());
                return applicationRepository.findAll(pageable).map(DtoMapper::mapToApplicationDTO);
        }

        /**
         * Get status history for an application
         */
        public List<ApplicationStatusHistory> getApplicationHistory(Long applicationId) {
                logger.debug("Fetching history for application: {}", applicationId);
                return historyRepository.findByApplicationIdOrderByChangedAtDesc(applicationId);
        }
}