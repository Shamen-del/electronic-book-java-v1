package com.example.demo.teacher;

import javax.persistence.*;

@Entity(name = "Teacher")
@Table(
        name = "teacher",
        uniqueConstraints = @UniqueConstraint(name = "teacher_email_unique", columnNames = "email")
)
public class Teacher {
    @SequenceGenerator(
            name = "teacher_sequence_generator",
            sequenceName = "teacher_sequence_generator",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "teacher_sequence_generator"
    )
    @Id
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

    @Column( name = "active",
             nullable = false
    )
    private boolean active;

    public Teacher() {}

    public Teacher(String firstName, String lastName, String email, Integer age, boolean active) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.active = active;
    }

    // Getters
    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }
    public boolean isActive() { return active; }

    // Setters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setAge(Integer age) { this.age = age; }
    public void setActive(boolean active) { this.active = active; }
}
