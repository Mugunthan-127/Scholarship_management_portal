package com.examly.springapp.controller;

import com.examly.springapp.entity.Scholarship;
import com.examly.springapp.service.ScholarshipService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/scholarships")
public class ScholarshipController {

    @Autowired
    private ScholarshipService scholarshipService;

    @PostMapping
    public ResponseEntity<?> createScholarship(@Valid @RequestBody Scholarship scholarship) {
        if (scholarship.getDeadline() != null && scholarship.getDeadline().isBefore(LocalDate.now())) {
            return ResponseEntity.badRequest().body("Deadline must be a future date.");
        }
        Scholarship created = scholarshipService.createScholarship(scholarship);
        return ResponseEntity.status(201).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Scholarship>> getAllScholarships(@RequestParam(required = false) Boolean active) {
        List<Scholarship> list = (active == null)
                ? scholarshipService.getAllScholarships()
                : scholarshipService.getScholarshipsByActive(active);
        return ResponseEntity.ok(list);
    }

@GetMapping("/{id}")
public ResponseEntity<Scholarship> getScholarshipById(@PathVariable Long id) {
    return scholarshipService.getScholarshipById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}





}
