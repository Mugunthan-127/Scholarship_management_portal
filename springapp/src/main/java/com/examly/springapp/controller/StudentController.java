package com.examly.springapp.controller;

import com.examly.springapp.entity.Student;
import com.examly.springapp.exception.ErrorResponse;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

  @Autowired
  private StudentService studentService;

  @PostMapping
public ResponseEntity<?> createStudent(@Valid @RequestBody Student student, BindingResult bindingResult) {
    if (bindingResult.hasErrors()) {
        // Get the first validation error message
        String errorMessage = bindingResult.getFieldErrors().stream()
            .findFirst()
            .map(fieldError -> fieldError.getDefaultMessage())
            .orElse("Validation failed");
        return ResponseEntity.badRequest()
               .body(new ErrorResponse(errorMessage));
    }
    
    Student createdStudent = studentService.createStudent(student);
    return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);
}


  @GetMapping
  public ResponseEntity<List<Student>> getAllStudents() {
    List<Student> students = studentService.getAllStudents();
    return ResponseEntity.ok(students);
  }

  @GetMapping("/{id}")
  public ResponseEntity<?> getStudentById(@PathVariable Long id) {
    return studentService.getStudentById(id)
        .map(ResponseEntity::ok)
        .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
  }
 @PutMapping("/{id}")
public ResponseEntity<?> updateStudent(
        @PathVariable Long id,
        @Valid @RequestBody Student student,
        BindingResult bindingResult) {

    if (bindingResult.hasErrors()) {
        String errorMessage = bindingResult.getFieldErrors().stream()
                .findFirst()
                .map(fieldError -> fieldError.getDefaultMessage())
                .orElse("Validation failed");
        return ResponseEntity.badRequest().body(new ErrorResponse(errorMessage));
    }

    Student updatedStudent = studentService.updateStudent(id, student);
    return ResponseEntity.ok(updatedStudent);
}

@DeleteMapping("/{id}")
public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
    studentService.deleteStudent(id);
    return ResponseEntity.noContent().build();
}



} 

