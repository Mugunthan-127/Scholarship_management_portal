package com.examly.springapp.service;

import com.examly.springapp.entity.Application;
import com.examly.springapp.entity.ApplicationStatus;
import com.examly.springapp.entity.Scholarship;
import com.examly.springapp.entity.Student;
import com.examly.springapp.repository.ApplicationRepository;
import com.examly.springapp.repository.ScholarshipRepository;
import com.examly.springapp.repository.StudentRepository;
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
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) {
            throw new IllegalArgumentException("Student not found");
        }

        Optional<Scholarship> scholarshipOpt = scholarshipRepository.findById(scholarshipId);
        if (scholarshipOpt.isEmpty()) {
            throw new IllegalArgumentException("Scholarship not found");
        }

        Application app = new Application();
        app.setStudent(studentOpt.get());
        app.setScholarship(scholarshipOpt.get());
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
        Optional<Application> appOpt = applicationRepository.findById(id);
        if (appOpt.isEmpty()) {
            throw new IllegalArgumentException("Application not found");
        }

        if (status == null || (!status.equals(ApplicationStatus.PENDING)
                && !status.equals(ApplicationStatus.APPROVED)
                && !status.equals(ApplicationStatus.REJECTED))) {
            throw new IllegalArgumentException("Status must be PENDING, APPROVED, or REJECTED");
        }

        Application app = appOpt.get();
        app.setStatus(status);
        app.setComments(comments);

        return applicationRepository.save(app);
    }

    public Optional<Application> getApplicationById(Long id) {
        return applicationRepository.findById(id);
    }
}