package com.example.demo.enrollment;

import com.example.demo.course.Course;
import com.example.demo.semester.Semester;
import com.example.demo.student.Student;
import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import java.time.LocalDateTime;
import static javax.persistence.GenerationType.SEQUENCE;

@Entity(name = "Enrollment")
@Table( name = "enrollment" )
public class Enrollment {
    @Id
    @SequenceGenerator(
            name = "enrollment_sequence",
            sequenceName = "enrollment_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "enrollment_sequence"
    )
    private Long id;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(
            name = "student_id", referencedColumnName = "id", foreignKey = @ForeignKey(name = "student_id_fk")
    )
    private Student student;

    @ManyToOne
    @JoinColumn(
            name = "course_id", referencedColumnName = "id", foreignKey = @ForeignKey(name = "course_id_fk")
    )
    private Course course;

    @ManyToOne
    @JoinColumn(
            name = "semester_id",
            referencedColumnName = "id",
            foreignKey = @ForeignKey(name = "semester_id_fk")
    )
    private Semester semester;

    @Column( name = "grade", columnDefinition = "TEXT" )
    private String grade;

    @Column( name = "enrollment_time", nullable = false )
    private LocalDateTime enrollmentTime;

    public Enrollment() {}

    public Enrollment(Student student, Course course, Semester semester, LocalDateTime enrollmentTime, String grade) {
        this.student = student;
        this.course = course;
        this.semester = semester;
        this.enrollmentTime = enrollmentTime;
        this.grade = grade;
    }

    // Getters
    public Long getId() { return id; }
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public Semester getSemester() { return semester; }
    public String getGrade() { return grade; }
    public LocalDateTime getEnrollmentTime() { return enrollmentTime; }

    // Setters
    public void addStudent(Student student) { this.student = student; }
    public void addCourse(Course course) { this.course = course; }
    public void setSemester(Semester semester) { this.semester = semester; }
    public void setGrade(String grade) { this.grade = grade; }
    public void setEnrollmentTime(LocalDateTime enrollmentTime) { this.enrollmentTime = enrollmentTime; }
}
