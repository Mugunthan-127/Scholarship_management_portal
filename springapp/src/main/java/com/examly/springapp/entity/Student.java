package com.examly.springapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "\\d{10}", message = "Phone number must be exactly 10 digits")
    private String phoneNumber;

    @NotBlank(message = "Department is required")
    private String department;

    @Min(value = 1, message = "Year of study must be at least 1")
    @Max(value = 4, message = "Year of study cannot be more than 4")
    private int yearOfStudy;

    @DecimalMin(value = "0.0", inclusive = true, message = "CGPA cannot be less than 0.0")
    @DecimalMax(value = "10.0", inclusive = true, message = "CGPA cannot be more than 10.0")
    private double cgpa;
}
