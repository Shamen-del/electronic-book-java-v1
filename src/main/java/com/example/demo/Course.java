package com.example.demo;

import com.example.demo.student.Student;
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

    @ManyToMany(
            mappedBy = "enrolledCourses",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE}
    )
    private List<Student> students = new ArrayList<>();

    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }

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

    // Setters
    public void setCourseName(String courseName){
        this.courseName = courseName;
    }
    public void setCredits(Integer credits){
        this.credits = credits;
    }
    public void setCoursePrerequisiteId(Course coursePrerequisiteId){
        this.coursePrerequisiteId = coursePrerequisiteId;
    }
}
