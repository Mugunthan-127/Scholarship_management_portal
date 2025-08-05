package com.examly.springapp.service;

import com.examly.springapp.entity.Scholarship;
import java.util.List;
import java.util.Optional;

public interface ScholarshipService {
    Scholarship createScholarship(Scholarship scholarship);
    List<Scholarship> getAllScholarships();
    List<Scholarship> getScholarshipsByActive(boolean isActive);
    Optional<Scholarship> getScholarshipById(Long id);
}
