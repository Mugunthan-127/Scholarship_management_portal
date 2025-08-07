package com.examly.springapp.repository;

import com.examly.springapp.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface ScholarshipRepository extends JpaRepository<Scholarship, Long> {
  List<Scholarship> findByIsActive(boolean isActive);
  List<Scholarship> findByIsActiveAndDeadlineAfter(boolean isActive, LocalDate date);
    @Query("SELECT s FROM Scholarship s WHERE s.isActive = true AND s.deadline > CURRENT_DATE")
    List<Scholarship> findActiveScholarships();


}
