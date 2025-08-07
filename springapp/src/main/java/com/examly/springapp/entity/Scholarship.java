package com.examly.springapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "scholarships")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Scholarship {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "Name is required")
  private String name;

  private String description;

  @DecimalMin(value = "0.0", message = "Amount must be positive")
  private double amount;

  @Future(message = "Deadline must be a future date")
  private LocalDate deadline;

  private String criteria;

  private Boolean isActive;
  @PrePersist
public void setDefaultActive() {
    if (this.isActive == null) {
        this.isActive = true;
    }
}

}
