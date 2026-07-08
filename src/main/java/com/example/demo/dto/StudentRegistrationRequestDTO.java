package com.example.demo.dto;

import com.example.demo.student.*;

public class StudentRegistrationRequestDTO {
    StudentIdCardRepository studentIdCardRepository;
    private String firstName;
    private String lastName;
    private String email;
    private Integer age;

    public StudentRegistrationRequestDTO() {}

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }

    // Setters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setAge(Integer age) { this.age = age; }
}
