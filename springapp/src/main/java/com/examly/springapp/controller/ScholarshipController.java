package com.examly.springapp.controller;

import com.examly.springapp.entity.Scholarship;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.service.ScholarshipService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/scholarships")
public class ScholarshipController {

  @Autowired
  private ScholarshipService scholarshipService;

@PostMapping
public ResponseEntity<?> createScholarship(@Valid @RequestBody Scholarship scholarship, 
                                         BindingResult result) {
    if (result.hasErrors()) {
        // This will automatically catch @Future validation failures
        return ResponseEntity.badRequest()
               .body(new ErrorResponse(result.getFieldError().getDefaultMessage()));
    }
    
    try {
        Scholarship saved = scholarshipService.createScholarship(scholarship);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    } catch (Exception e) {
        return ResponseEntity.internalServerError()
               .body(new ErrorResponse("Failed to create scholarship"));
    }
}

  @GetMapping
  public ResponseEntity<List<Scholarship>> getScholarships(@RequestParam(required = false) Boolean active) {
    if (active != null) {
      return ResponseEntity.ok(scholarshipService.getScholarshipsByActive(active));
    }
    return ResponseEntity.ok(scholarshipService.getAllScholarships());
  }

  @GetMapping("/{id}")
  public ResponseEntity<?> getScholarshipById(@PathVariable Long id) {
    Optional<Scholarship> scholarship = scholarshipService.getScholarshipById(id);
    if (scholarship.isEmpty()) {
      throw new ResourceNotFoundException("Scholarship not found");
    }
    return ResponseEntity.ok(scholarship.get());
  }

  @PutMapping("/{id}")
public ResponseEntity<?> updateScholarship(@PathVariable Long id,
                                           @Valid @RequestBody Scholarship scholarship,
                                           BindingResult result) {
    if (result.hasErrors()) {
        return ResponseEntity.badRequest()
               .body(new ErrorResponse(result.getFieldError().getDefaultMessage()));
    }

    try {
        Scholarship updated = scholarshipService.updateScholarship(id, scholarship);
        return ResponseEntity.ok(updated);
    } catch (ResourceNotFoundException e) {
        throw e;
    } catch (Exception e) {
        return ResponseEntity.internalServerError()
               .body(new ErrorResponse("Failed to update scholarship"));
    }
}
@DeleteMapping("/{id}")
public ResponseEntity<?> deleteScholarship(@PathVariable Long id) {
    try {
        scholarshipService.deleteScholarship(id);
        return ResponseEntity.noContent().build();
    } catch (ResourceNotFoundException e) {
        throw e;
    } catch (Exception e) {
        return ResponseEntity.internalServerError()
               .body(new ErrorResponse("Failed to delete scholarship"));
    }
}


  static class ErrorResponse {
    private String message;
    public ErrorResponse(String message) { this.message = message; }
    public String getMessage() { return message; }
  }
} 

