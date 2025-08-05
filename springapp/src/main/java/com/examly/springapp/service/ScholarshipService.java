package com.examly.springapp.service;

import com.examly.springapp.entity.Scholarship;
import com.examly.springapp.repository.ScholarshipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ScholarshipService {

    @Autowired
    private ScholarshipRepository scholarshipRepository;

    public Scholarship createScholarship(Scholarship scholarship) {
        return scholarshipRepository.save(scholarship);
    }

    public List<Scholarship> getAllScholarships() {
        return scholarshipRepository.findAll();
    }

    public Optional<Scholarship> getScholarshipById(Long id) {
        return scholarshipRepository.findById(id);
    }

    public List<Scholarship> getScholarshipsByActive(boolean isActive) {
        return isActive ? scholarshipRepository.findByIsActiveTrue()
                        : scholarshipRepository.findByIsActiveFalse();
    }
    public List<Scholarship> getActiveScholarships() {
    return scholarshipRepository.findByIsActiveTrue();
}

    public ResponseEntity<?> findById(Long id) {
    Optional<Scholarship> scholarship = scholarshipRepository.findById(id);
    if (scholarship.isPresent()) {
        return ResponseEntity.ok(scholarship.get());
    } else {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Scholarship not found");
    }
}


}
