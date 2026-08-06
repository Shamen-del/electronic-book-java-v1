package com.example.demo.dto;

import java.time.LocalDateTime;

public class EnrollmentResponseDTO {
    private Long id;
    private String studentName;
    private String courseName;
    private String semesterName;
    private String grade;
    private LocalDateTime enrollmentTime;

    public EnrollmentResponseDTO(Long id, String studentName,
                                 String courseName, String semesterName,
                                 String grade, LocalDateTime enrollmentTime) {
        this.id = id;
        this.studentName = studentName;
        this.courseName = courseName;
        this.semesterName = semesterName;
        this.grade = grade;
        this.enrollmentTime = enrollmentTime;
    }

    // Getters
    public Long getId() { return id; }
    public String getStudentName() { return studentName; }
    public String getCourseName() { return courseName; }
    public String getSemesterName() { return semesterName; }
    public String getGrade() { return grade; }
    public LocalDateTime getEnrollmentTime() { return enrollmentTime; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public void setSemesterName(String semesterName) { this.semesterName = semesterName; }
    public void setGrade(String grade) { this.grade = grade; }
    public void setLocalDateTime(LocalDateTime enrollmentTime) { this.enrollmentTime = enrollmentTime; }
}
