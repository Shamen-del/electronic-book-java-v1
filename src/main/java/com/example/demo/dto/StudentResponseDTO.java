package com.example.demo.dto;

import java.util.List;

public class StudentResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Integer age;
    private String cardNumber;
    private List<String> enrolledCourses;

    public StudentResponseDTO(
            Long id,
            String firstName,
            String lastName,
            String email,
            Integer age,
            String cardNumber,
            List<String> enrolledCourses
    ) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.cardNumber = cardNumber;
        this.enrolledCourses = enrolledCourses;
    }

    // Getters
    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }
    public String getCardNumber() { return cardNumber; }
    public List<String> getEnrolledCourses() { return enrolledCourses; }

    // Setters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setAge(Integer age) { this.age = age; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }
    public void setEnrolledCourses(List<String> enrolledCourses) { this.enrolledCourses = enrolledCourses; }
}
