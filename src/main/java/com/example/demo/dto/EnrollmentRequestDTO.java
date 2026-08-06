package com.example.demo.dto;

public class EnrollmentRequestDTO {
    private Long studentId;
    private Long courseId;
    private Long semesterId;

    // Getters
    public Long getStudentId() { return studentId; }
    public Long getCourseId() { return courseId; }
    public Long getSemesterId() { return semesterId; }

    // Setters
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public void setSemesterId(Long semesterId) { this.semesterId = semesterId; }
}
