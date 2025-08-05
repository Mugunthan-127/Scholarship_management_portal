package com.examly.springapp.controller;

import com.examly.springapp.entity.Scholarship;
import com.examly.springapp.service.ScholarshipService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/scholarships")
public class ScholarshipController {

    @Autowired
    private ScholarshipService scholarshipService;

    // ✅ CREATE a scholarship
    @PostMapping
    public ResponseEntity<?> createScholarship(@Valid @RequestBody Scholarship scholarship) {
        if (scholarship.getDeadline() != null && scholarship.getDeadline().isBefore(LocalDate.now())) {
            return ResponseEntity.badRequest().body("Deadline must be in the future");
        }
        Scholarship saved = scholarshipService.createScholarship(scholarship);
        return ResponseEntity.status(201).body(saved);
    }

    // ✅ GET all scholarships
    @GetMapping
    public ResponseEntity<List<Scholarship>> getAllScholarships(@RequestParam(required = false) Boolean active) {
        if (active != null && active) {
            return ResponseEntity.ok(scholarshipService.getScholarshipsByActive(true));
        } else {
            return ResponseEntity.ok(scholarshipService.getAllScholarships());
        }
    }

    // ✅ GET by ID
    @GetMapping("/{id}")
public ResponseEntity<?> getScholarshipById(@PathVariable Long id) {
    Optional<Scholarship> optionalScholarship = scholarshipService.getScholarshipById(id);
    if (optionalScholarship.isPresent()) {
        return ResponseEntity.ok(optionalScholarship.get());
    } else {
        return ResponseEntity.status(404).body(Map.of("message", "Scholarship not found"));
    }
}

}
