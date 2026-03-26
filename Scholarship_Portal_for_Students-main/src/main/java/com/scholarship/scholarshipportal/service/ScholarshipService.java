package com.scholarship.scholarshipportal.service;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.scholarship.scholarshipportal.dto.ScholarshipDTO;
import com.scholarship.scholarshipportal.entity.Scholarship;
import com.scholarship.scholarshipportal.entity.Student;
import com.scholarship.scholarshipportal.entity.User;
import com.scholarship.scholarshipportal.exception.ResourceNotFoundException;
import com.scholarship.scholarshipportal.repository.ScholarshipRepository;
import com.scholarship.scholarshipportal.repository.StudentRepository;
import com.scholarship.scholarshipportal.repository.UserRepository;
import com.scholarship.scholarshipportal.util.DtoMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.stream.Collectors;

/**
 * Enhanced Scholarship Service with soft delete, logging and audit trails
 */
@Service
public class ScholarshipService {

    private static final Logger logger = LoggerFactory.getLogger(ScholarshipService.class);

    private final ScholarshipRepository scholarshipRepository;
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final AuditService auditService;

    public ScholarshipService(ScholarshipRepository scholarshipRepository,
            StudentRepository studentRepository,
            UserRepository userRepository,
            AuditService auditService) {
        this.scholarshipRepository = scholarshipRepository;
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.auditService = auditService;
    }

    public ScholarshipDTO createScholarship(ScholarshipDTO scholarshipDTO, String username) {
        logger.info("Creating scholarship: {} by user: {}", scholarshipDTO.getTitle(), username);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Scholarship scholarship = new Scholarship();
        scholarship.setTitle(scholarshipDTO.getTitle());
        scholarship.setDescription(scholarshipDTO.getDescription());
        scholarship.setMinCgpa(scholarshipDTO.getMinCgpa());
        scholarship.setMaxIncome(scholarshipDTO.getMaxIncome());
        scholarship.setCategory(scholarshipDTO.getCategory());
        scholarship.setAmount(scholarshipDTO.getAmount());
        scholarship.setDeadline(scholarshipDTO.getDeadline());
        scholarship.setCreatedBy(user);
        scholarship.setIsActive(true);
        scholarship.setIsDeleted(false);

        Scholarship saved = scholarshipRepository.save(scholarship);

        // Log audit
        auditService.logAction("CREATE", username, "SCHOLARSHIP", saved.getId(),
                "Created scholarship: " + saved.getTitle());

        logger.info("Scholarship created successfully: ID {} - {}", saved.getId(), saved.getTitle());
        return DtoMapper.mapToScholarshipDTO(saved);
    }

    public Page<ScholarshipDTO> getAllScholarships(Pageable pageable) {
        logger.debug("Fetching all scholarships (excluding deleted), page: {}", pageable.getPageNumber());
        // Only return non-deleted scholarships
        return scholarshipRepository.findAllByIsDeletedFalse(pageable)
                .map(DtoMapper::mapToScholarshipDTO);
    }

    /**
     * Get scholarship by ID
     */
    public ScholarshipDTO getScholarshipById(Long id) {
        logger.debug("Fetching scholarship by ID: {}", id);
        Scholarship scholarship = scholarshipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scholarship not found with ID: " + id));
        
        if (scholarship.getIsDeleted()) {
            throw new ResourceNotFoundException("Scholarship has been deleted");
        }
        
        return DtoMapper.mapToScholarshipDTO(scholarship);
    }

    /**
     * Soft delete - mark as deleted instead of physical delete
     */
    public void deleteScholarship(Long id) {
        logger.info("Soft deleting scholarship: ID {}", id);

        Scholarship scholarship = scholarshipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scholarship not found"));

        scholarship.setIsDeleted(true);
        scholarship.setIsActive(false);
        scholarshipRepository.save(scholarship);

        // Log audit
        auditService.logAction("DELETE", "ADMIN", "SCHOLARSHIP", id,
                "Soft deleted scholarship: " + scholarship.getTitle());

        logger.info("Scholarship soft deleted: ID {} - {}", id, scholarship.getTitle());
    }

    /**
     * Hard delete (for admin cleanup)
     */
    public void hardDeleteScholarship(Long id) {
        logger.warn("Hard deleting scholarship: ID {}", id);
        scholarshipRepository.deleteById(id);
        auditService.logAction("HARD_DELETE", "ADMIN", "SCHOLARSHIP", id,
                "Permanently deleted scholarship");
    }

    /**
     * Enhanced eligibility engine with validation
     */
    public List<ScholarshipDTO> getEligibleScholarships(String username) {
        logger.info("Fetching eligible scholarships for user: {}", username);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Student student = studentRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student profile not found. Please complete your profile first."));

        List<Scholarship> eligible = scholarshipRepository.findEligibleScholarships(
                student.getCgpa(),
                student.getAnnualIncome(),
                student.getCategory(),
                LocalDate.now());

        logger.info("Found {} eligible scholarships for user: {}", eligible.size(), username);
        return eligible.stream()
                .map(DtoMapper::mapToScholarshipDTO)
                .collect(Collectors.toList());
    }
}