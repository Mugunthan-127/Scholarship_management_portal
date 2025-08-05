package com.examly.springapp.controller;

import com.examly.springapp.entity.Student;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody @Valid Student student) {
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
    Optional<Student> studentOptional = studentService.getStudentById(id);

    if (studentOptional.isPresent()) {
        return ResponseEntity.ok(studentOptional.get());
    } else {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
    }
}


}
