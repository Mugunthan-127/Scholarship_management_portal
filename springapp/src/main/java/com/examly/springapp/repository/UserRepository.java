package com.examly.springapp.repository;

import com.examly.springapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email); // for login
}
