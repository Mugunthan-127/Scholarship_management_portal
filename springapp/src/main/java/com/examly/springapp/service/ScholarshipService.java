package com.examly.springapp.service;

import com.examly.springapp.entity.Scholarship;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.repository.ScholarshipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public interface ScholarshipService {
    Scholarship createScholarship(Scholarship scholarship);
    List<Scholarship> getAllScholarships();
    List<Scholarship> getScholarshipsByActive(boolean isActive);
    Optional<Scholarship> getScholarshipById(Long id);
}

@Service
class ScholarshipServiceImpl implements ScholarshipService {
    @Autowired
    private ScholarshipRepository scholarshipRepository;

    @Override
    public Scholarship createScholarship(Scholarship scholarship) {
        if (scholarship.getDeadline().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Deadline must be a future date");
        }
        return scholarshipRepository.save(scholarship);
    }

    @Override
    public List<Scholarship> getAllScholarships() {
        return scholarshipRepository.findAll();
    }

    @Override
    public List<Scholarship> getScholarshipsByActive(boolean isActive) {
        return scholarshipRepository.findByIsActive(isActive);
    }

    @Override
    public Optional<Scholarship> getScholarshipById(Long id) {
        return scholarshipRepository.findById(id);
    }
}
