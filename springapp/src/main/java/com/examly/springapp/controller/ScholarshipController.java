package com.examly.springapp.controller;

import com.examly.springapp.entity.Scholarship;
import com.examly.springapp.service.ScholarshipService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
public ResponseEntity<Scholarship> createScholarship(@Valid @RequestBody Scholarship scholarship) {
    Scholarship saved = scholarshipService.createScholarship(scholarship);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
}


    @GetMapping
public ResponseEntity<List<Scholarship>> getAllScholarships() {
    return ResponseEntity.ok(scholarshipService.getAllScholarships());
}


@GetMapping("/{id}")
public ResponseEntity<?> getScholarshipById(@PathVariable Long id) {
    return scholarshipService.findById(id);
}

@GetMapping
public ResponseEntity<List<Scholarship>> getScholarships(@RequestParam(required = false) Boolean active) {
    if (Boolean.TRUE.equals(active)) {
        return ResponseEntity.ok(scholarshipService.getActiveScholarships());
    } else {
        return ResponseEntity.ok(scholarshipService.getAllScholarships());
    }
}






}
