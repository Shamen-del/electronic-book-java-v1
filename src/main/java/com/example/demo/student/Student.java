package com.example.demo.student;

import com.example.demo.course.Course;
import com.example.demo.Enrollment;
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

    @OneToMany(
            mappedBy = "student",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Enrollment> enrollments = new ArrayList<>();

    public Student(String firstName, String lastName, String email, Integer age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
    }

    public Student() {}

    // Getters
    public Long getId() {
        return this.id;
    }
    public String getFirstName() {
        return this.firstName;
    }
    public String getLastName() {
        return this.lastName;
    }
    public String getEmail() {
        return this.email;
    }
    public Integer getAge() {
        return this.age;
    }
    public StudentIdCard getStudentIdCard(){
        return studentIdCard;
    }
    public List<Enrollment> getEnrollments() { return enrollments; }
    public List<Course> getCourses() {
        List<Course> courses = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            courses.add(enrollment.getCourse());
        }
        return courses;
    }

    // Setters
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setAge(Integer age){
        this.age = age;
    }
    public void setStudentIdCard(StudentIdCard studentIdCard){
        this.studentIdCard = studentIdCard;
    }
    public void enrollInCourse(Course course, String grade) {
        Enrollment enrollment = new Enrollment(this, course, java.time.LocalDateTime.now(), grade);
        this.enrollments.add(enrollment);
    }
    public void unenrollFromCourse(Course course) {
        enrollments.removeIf(enrollment -> enrollment.getCourse().equals(course));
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
