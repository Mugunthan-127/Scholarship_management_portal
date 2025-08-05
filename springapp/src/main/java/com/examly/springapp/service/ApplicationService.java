package com.examly.springapp.service;

import com.examly.springapp.entity.Application;
import com.examly.springapp.entity.ApplicationStatus;
import com.examly.springapp.entity.Scholarship;
import com.examly.springapp.entity.Student;
import com.examly.springapp.repository.ApplicationRepository;
import com.examly.springapp.repository.ScholarshipRepository;
import com.examly.springapp.repository.StudentRepository;
import com.examly.springapp.exception.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ScholarshipRepository scholarshipRepository;

    public Application createApplication(Long studentId, Long scholarshipId, String documents) {
        if (studentId == null || scholarshipId == null) {
            throw new BadRequestException("Student ID and Scholarship ID must be provided");
        }

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new BadRequestException("Student not found"));

        Scholarship scholarship = scholarshipRepository.findById(scholarshipId)
                .orElseThrow(() -> new BadRequestException("Scholarship not found"));

        if (scholarship.getDeadline() != null && scholarship.getDeadline().isBefore(LocalDate.now())) {
            throw new BadRequestException("Scholarship deadline has already passed");
        }

        Application app = new Application();
        app.setStudent(student);
        app.setScholarship(scholarship);
        app.setDocuments(documents);
        app.setApplicationDate(LocalDate.now());
        app.setStatus(ApplicationStatus.PENDING);

        return applicationRepository.save(app);
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public List<Application> getApplicationsByStatus(ApplicationStatus status) {
        return applicationRepository.findByStatus(status);
    }

    public Application updateApplicationStatus(Long id, ApplicationStatus status, String comments) {
        Application app = applicationRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Application not found"));

        if (status == null || (!status.equals(ApplicationStatus.PENDING)
                && !status.equals(ApplicationStatus.APPROVED)
                && !status.equals(ApplicationStatus.REJECTED))) {
            throw new BadRequestException("Status must be PENDING, APPROVED, or REJECTED");
        }

        app.setStatus(status);
        app.setComments(comments);

        return applicationRepository.save(app);
    }

    public Optional<Application> getApplicationById(Long id) {
        return applicationRepository.findById(id);
    }
}
