package com.example.demo.dto;

import java.util.List;

public class CourseResponseDTO {
    private Long id;
    private String courseName;
    private Integer credits;
    private Long prerequisiteId;
    private List<String> enrolledStudents;

    public CourseResponseDTO(
            Long id,
            String courseName,
            Integer credits,
            Long prerequisiteId,
            List<String> enrolledStudents
    ) {
        this.id = id;
        this.courseName = courseName;
        this.credits = credits;
        this.prerequisiteId = prerequisiteId;
        this.enrolledStudents = enrolledStudents;
    }

    // Getters
    public Long getId() { return id; }
    public String getCourseName() { return courseName; }
    public Integer getCredits() { return credits; }
    public Long getPrerequisiteId() { return prerequisiteId; }
    public List<String> getEnrolledStudents() { return enrolledStudents; }

    // Setters
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public void setCredits(Integer credits) { this.credits = credits; }
    public void setEnrolledStudents(List<String> enrolledStudents) { this.enrolledStudents = enrolledStudents; }
}
