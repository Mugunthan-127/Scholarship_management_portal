package com.examly.springapp.service;

import com.examly.springapp.entity.Student;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Interface
public interface StudentService {
    Student createStudent(Student student);
    List<Student> getAllStudents();
    Optional<Student> getStudentById(Long id);
    Student updateStudent(Long id, Student student); // NEW
    void deleteStudent(Long id); // NEW
}

// Implementation
@Service
class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setPhoneNumber(student.getPhoneNumber()); // ✅ Corrected field
        existing.setDepartment(student.getDepartment());
        existing.setYearOfStudy(student.getYearOfStudy());
        existing.setCgpa(student.getCgpa());

        return studentRepository.save(existing);
    }

    @Override
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found");
        }
        studentRepository.deleteById(id);
    }
}
