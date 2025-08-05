package com.examly.springapp.repository;

import com.examly.springapp.entity.Scholarship;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScholarshipRepository extends JpaRepository<Scholarship, Long> {
    List<Scholarship> findByIsActiveTrue();
    List<Scholarship> findByIsActiveFalse();
}
