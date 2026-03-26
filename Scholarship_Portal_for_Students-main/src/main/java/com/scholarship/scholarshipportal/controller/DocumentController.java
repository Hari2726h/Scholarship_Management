package com.scholarship.scholarshipportal.controller;

import com.scholarship.scholarshipportal.dto.ApiResponse;
import com.scholarship.scholarshipportal.dto.FileUploadDTO;
import com.scholarship.scholarshipportal.entity.StudentDocument;
import com.scholarship.scholarshipportal.service.FileUploadService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Controller for handling student document uploads
 */
@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final FileUploadService fileUploadService;

    public DocumentController(FileUploadService fileUploadService) {
        this.fileUploadService = fileUploadService;
    }

    /**
     * Upload student document
     */
    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<FileUploadDTO>> uploadDocument(
            @RequestParam("file") MultipartFile file,
            @RequestParam("documentType") String documentType,
            Authentication authentication) {

        String username = authentication.getName();
        StudentDocument document = fileUploadService.uploadDocument(file, username, documentType);

        FileUploadDTO response = new FileUploadDTO(
                document.getId(),
                document.getFileName(),
                document.getDocumentType(),
                document.getFileSize(),
                "File uploaded successfully"
        );

        return ResponseEntity.ok(ApiResponse.success("Document uploaded successfully", response));
    }

    /**
     * Get all documents for authenticated student
     */
    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<StudentDocument>>> getMyDocuments(Authentication authentication) {
        String username = authentication.getName();
        List<StudentDocument> documents = fileUploadService.getStudentDocuments(username);
        return ResponseEntity.ok(ApiResponse.success("Documents retrieved successfully", documents));
    }

    /**
     * Delete document
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteDocument(
            @PathVariable Long id,
            Authentication authentication) {

        String username = authentication.getName();
        fileUploadService.deleteDocument(id, username);
        return ResponseEntity.ok(ApiResponse.success("Document deleted successfully", null));
    }
}
