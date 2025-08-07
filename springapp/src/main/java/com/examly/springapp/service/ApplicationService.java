package com.examly.springapp.service;

import com.examly.springapp.entity.*;
import com.examly.springapp.exception.BadRequestException;
import com.examly.springapp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ScholarshipRepository scholarshipRepository; // Renamed for clarity

    public Application createApplication(Long studentId, Long scholarshipId, String documents) {
        // 1. Find student (exact match to test expectation)
        //Student student = studentRepository.findById(studentId)
        
        Student student = studentRepository.findById(studentId)
           .orElseThrow(() -> new IllegalArgumentException("Student not found"));
        
        // 2. Find scholarship (was missing in your code)
        Scholarship scholarship = scholarshipRepository.findById(scholarshipId)
            .orElseThrow(() -> new IllegalArgumentException("Scholarship not found"));

        // 3. Create application
        Application app = new Application();
        app.setStudent(student);
        app.setScholarship(scholarship); // Set the found scholarship entity
        app.setDocuments(documents);
        app.setApplicationDate(LocalDate.now());
        app.setStatus(ApplicationStatus.PENDING);

        return applicationRepository.save(app);
    }

    // ... keep other methods unchanged ...

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public List<Application> getApplicationsByStatus(ApplicationStatus status) {
        return applicationRepository.findByStatus(status);
    }

    public Optional<Application> getApplicationById(Long id) {
        return applicationRepository.findById(id);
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

    // ✅ Add DELETE logic here
    public void deleteApplication(Long id) {
        if (!applicationRepository.existsById(id)) {
            throw new NoSuchElementException("Application not found");
        }
        applicationRepository.deleteById(id);
    }
}