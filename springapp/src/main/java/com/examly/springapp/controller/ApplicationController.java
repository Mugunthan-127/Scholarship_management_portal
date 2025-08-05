// ApplicationController.java
package com.examly.springapp.controller;

import com.examly.springapp.entity.*;
import com.examly.springapp.service.ApplicationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping
    public ResponseEntity<?> createApplication(@Valid @RequestBody CreateApplicationRequest request) {
        try {
            Application created = applicationService.createApplication(request.getStudentId(), request.getScholarshipId(), request.getDocuments());
            return ResponseEntity.status(201).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllApplications(@RequestParam(value = "status", required = false) String status) {
        if (status != null) {
            try {
                ApplicationStatus enumStatus = ApplicationStatus.valueOf(status.toUpperCase());
                return ResponseEntity.ok(applicationService.getApplicationsByStatus(enumStatus));
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body(new ErrorResponse("Invalid status value"));
            }
        }
        return ResponseEntity.ok(applicationService.getAllApplications());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getApplicationById(@PathVariable Long id) {
        Optional<Application> app = applicationService.getApplicationById(id);
if (app.isPresent()) {
    return ResponseEntity.ok(app.get());
} else {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("Application not found"));
}
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @Valid @RequestBody UpdateApplicationStatusRequest request) {
        try {
            ApplicationStatus status = ApplicationStatus.valueOf(request.getStatus().toUpperCase());
            Application updated = applicationService.updateApplicationStatus(id, status, request.getComments());
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.status(404).body(new ErrorResponse(e.getMessage()));
            }
            return ResponseEntity.badRequest().body(new ErrorResponse("Status must be PENDING, APPROVED, or REJECTED"));
        }
    }

    public static class CreateApplicationRequest {
        @NotNull private Long studentId;
        @NotNull private Long scholarshipId;
        @NotBlank private String documents;
        public Long getStudentId() { return studentId; }
        public void setStudentId(Long studentId) { this.studentId = studentId; }
        public Long getScholarshipId() { return scholarshipId; }
        public void setScholarshipId(Long scholarshipId) { this.scholarshipId = scholarshipId; }
        public String getDocuments() { return documents; }
        public void setDocuments(String documents) { this.documents = documents; }
    }

    public static class UpdateApplicationStatusRequest {
        @NotBlank private String status;
        private String comments;
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getComments() { return comments; }
        public void setComments(String comments) { this.comments = comments; }
    }

    public static class ErrorResponse {
        private String message;
        public ErrorResponse(String message) { this.message = message; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}
