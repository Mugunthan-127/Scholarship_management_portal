package com.examly.springapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class Scholarship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Scholarship name is required")
    @Size(min = 5, max = 100, message = "Name must be 5 to 100 characters")
    private String name;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @Positive(message = "Amount must be positive")
    private Double amount;

    @Future(message = "Deadline must be a future date")
    private LocalDate deadline;

    @NotBlank(message = "Criteria is required")
    private String criteria;

    private boolean isActive;

    // Constructors
    public Scholarship() {}

    public Scholarship(Long id, String name, String description, Double amount, LocalDate deadline, String criteria, boolean isActive) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.deadline = deadline;
        this.criteria = criteria;
        this.isActive = isActive;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }

    public String getCriteria() { return criteria; }
    public void setCriteria(String criteria) { this.criteria = criteria; }

    public boolean getIsActive() { return isActive; }
    public void setIsActive(boolean isActive) { this.isActive = isActive; }
}
