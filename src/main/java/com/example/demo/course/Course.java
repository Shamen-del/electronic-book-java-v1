package com.example.demo.course;

import com.example.demo.Enrollment;
import com.example.demo.student.Student;
import com.example.demo.teacher.Teacher;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity(name = "Course")
@Table( name = "course" )
public class Course {
    @Id
    @SequenceGenerator(
            name = "course_id_sequence",
            sequenceName = "course_id_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "course_id_sequence",
            strategy = GenerationType.SEQUENCE
    )
    @Column(updatable = false)
    private Long id;

    @Column(
            name = "title",
            nullable = false,
            unique = true,
            columnDefinition = "TEXT"
    )
    private String courseName;

    @Column(
            name = "credits",
            nullable = false
    )
    private Integer credits;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "course_requisite_id",
            referencedColumnName = "id",
            foreignKey = @ForeignKey(name = "course_prerequisite_fk")
    )
    private Course coursePrerequisiteId;

    @JsonIgnore
    @OneToMany(
            mappedBy = "course"
    )
    private List<Enrollment> enrollments = new ArrayList<>();

    @ManyToOne
    @JoinColumn(
            name = "teacher_id",
            referencedColumnName = "id",
            nullable = true,
            foreignKey = @ForeignKey(name = "course_teacher_fk")
    )
    private Teacher teacher;

    public Course(){}

    public Course(String courseName, Integer credits, Course coursePrerequisiteId){
        this.courseName = courseName;
        this.credits = credits;
        this.coursePrerequisiteId = coursePrerequisiteId;
    }

    // Getters
    public String getCourseName(){
        return courseName;
    }
    public Integer getCredits(){
        return credits;
    }
    public Course getCoursePrerequisiteId(){
        return coursePrerequisiteId;
    }
    public List<Enrollment> getEnrollments() { return enrollments; }
    @JsonIgnore
    public List<Student> getStudents() {
        List<Student> students = new ArrayList<>();
        for (Enrollment enrollment: enrollments) {
            students.add(enrollment.getStudent());
        }
        return students;
    }
    public Teacher getTeacher() { return teacher; }

    // Setters
    public void setCourseName(String courseName){
        this.courseName = courseName;
    }
    public void setCredits(Integer credits){
        this.credits = credits;
    }
    public void setCoursePrerequisiteId(Course coursePrerequisiteId) {
        this.coursePrerequisiteId = coursePrerequisiteId;
    }
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }
}
