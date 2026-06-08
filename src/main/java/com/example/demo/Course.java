package com.example.demo;

import javax.persistence.*;

@Entity(name = "Course")
@Table(
        name = "course",
        uniqueConstraints = {
                @UniqueConstraint(name = "course_name_unique", columnNames = "course_name")
        }
)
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
    private Long id;

    @Column(
            name = "course_name",
            nullable = false,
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
