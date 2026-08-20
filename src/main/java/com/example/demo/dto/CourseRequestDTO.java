package com.example.demo.dto;

public class CourseRequestDTO {
    private String courseName;
    private Integer credits;
    private Long coursePrerequisiteId;
    private Long teacherId;

    // Getters
    public String getCourseName() { return courseName; }
    public Integer getCredits() { return credits; }
    public Long getCoursePrerequisiteId() { return coursePrerequisiteId; }
    public Long getTeacherId() { return teacherId; }

    // Setters
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public void setCredits(Integer credits) { this.credits = credits; }
    public void setCoursePrerequisiteId(Long coursePrerequisiteId) { this.coursePrerequisiteId = coursePrerequisiteId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }
}
