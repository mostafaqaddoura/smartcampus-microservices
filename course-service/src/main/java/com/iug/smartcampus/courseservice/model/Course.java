package com.iug.smartcampus.courseservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/**
 * Course entity representing an academic course offered at IUG.
 */
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Course code is required")
    @Column(unique = true, nullable = false)
    private String courseCode;

    @NotBlank(message = "Course name is required")
    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    @Min(1)
    @Column(nullable = false)
    private int creditHours;

    @NotBlank
    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private int maxCapacity;

    @Column(nullable = false)
    private String instructorName;

    // Default constructor
    public Course() {}

    public Course(String courseCode, String name, String description, int creditHours,
                  String department, int maxCapacity, String instructorName) {
        this.courseCode = courseCode;
        this.name = name;
        this.description = description;
        this.creditHours = creditHours;
        this.department = department;
        this.maxCapacity = maxCapacity;
        this.instructorName = instructorName;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getCreditHours() { return creditHours; }
    public void setCreditHours(int creditHours) { this.creditHours = creditHours; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public int getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }
    public String getInstructorName() { return instructorName; }
    public void setInstructorName(String instructorName) { this.instructorName = instructorName; }
}
