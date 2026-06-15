package com.example.demo.student;

import com.example.demo.Course;

import javax.persistence.*;

import java.util.ArrayList;
import java.util.List;

import static javax.persistence.GenerationType.SEQUENCE;

@Entity(name = "Student")
@Table(
        name = "student",
        uniqueConstraints = {
                @UniqueConstraint(name = "student_email_unique", columnNames = "email")
        }
)
public class Student {

    @Id
    @SequenceGenerator(
            name = "student_sequence",
            sequenceName = "student_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "student_sequence"
    )

    @Column(
            name = "id",
            updatable = false
    )
    private Long id;

    @Column(
            name = "first_name",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String firstName;

    @Column(
            name = "last_name",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String lastName;

    @Column(
            name = "email",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String email;

    @Column(
            name = "age",
            nullable = false
    )
    private Integer age;

    @OneToOne(
            mappedBy = "student",
            orphanRemoval = true,
            cascade = {CascadeType.PERSIST, CascadeType.REMOVE}
    )
    private StudentIdCard studentIdCard;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "student_course_enrollment",
            joinColumns = @JoinColumn(
                    name = "student_id",
                    referencedColumnName = "id",
                    foreignKey = @ForeignKey(name = "enrollment_student_fk")
            ),
            inverseJoinColumns = @JoinColumn(
                    name = "course_id",
                    referencedColumnName = "id",
                    foreignKey = @ForeignKey(name = "enrollment_course_fk")
            )
    )
    private List<Course> enrolledCourses = new ArrayList<>();

    public List<Course> getEnrolledCourses() { return enrolledCourses; }

    public void setEnrolledCourses(List<Course> enrolledCourses) { this.enrolledCourses = enrolledCourses; }

    public void addCourse(Course course) {
        if(!this.enrolledCourses.contains(course)) {
            this.enrolledCourses.add(course);
        }
    }

    public Student(String firstName, String lastName, String email, Integer age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
    }

    public Student() {

    }

    public Long getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public Integer getAge() {
        return this.age;
    }

    public void setAge(Integer age){
        this.age = age;
    }

    public StudentIdCard getStudentIdCard(){
        return studentIdCard;
    }

    public void setStudentIdCard(StudentIdCard studentIdCard){
        this.studentIdCard = studentIdCard;
    }

    @Override
    public String toString() {
        return "Student {" +
                "id=" + id +
                ", firstName=" + firstName + "\n" +
                ", lastName=" + lastName + "\n" +
                ", email=" + email + "\n" +
                ", age=" + age +
                "}";
    }
}
