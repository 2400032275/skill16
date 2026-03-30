package com.klef.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Schema(description = "Student Entity")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Student ID", example = "1")
    private Long id;

    @NotBlank(message = "Name is required")
    @Schema(description = "Student Name", example = "Prasanna")
    private String name;

    @Email(message = "Invalid email")
    @Schema(description = "Email", example = "prasanna@gmail.com")
    private String email;

    @Schema(description = "Course", example = "B.Tech")
    private String course;

    // Getters & Setters

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }

    public void setCourse(String course) { this.course = course; }
}