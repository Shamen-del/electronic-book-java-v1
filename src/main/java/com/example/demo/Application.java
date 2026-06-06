package com.example.demo;

import com.example.demo.student.Student;
import com.example.demo.student.StudentRepository;
import com.example.demo.student.StudentIdCard;
import com.example.demo.student.StudentIdCardRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(StudentRepository studentRepository, StudentIdCardRepository studentIdCardRepository){
        return args -> {
            Student sean = new Student("Sean", "Johnson", "sean@gmail.com", 19);
            studentRepository.save(sean);

            Student alex = new Student("Alex", "Smith", "alex@gmail.com", 22);
            studentRepository.save(alex);

            System.out.println("--- TESTING JQPL CUSTOM QUERIES---");

            // Test 1: Fetching the entire object using 'SELECT s'
            System.out.println("Executing Test 1 (SELECT s):");
            studentRepository.getStudentByEmailJPQL("alex@gmail.com")
                    .ifPresentOrElse(
                            student -> System.out.println("Success! Found full object for: " + student.getFirstName() + " " + student.getLastName()),
                            () -> System.out.println("Student not found!")
                    );

            // Test 2: Fetching just a specific string column using 'SELECT s.email'
            System.out.println("\nExecuting Test 2 (SELECT s.email):");
            List<String> emails = studentRepository.getStudentEmailsByFirstNameJQPL("Sean");
            System.out.println("Found matching email string addresses:");
            emails.forEach(email -> System.out.println("- " + email));

            System.out.println("\n--- TESTING ONE-TO-ONE RELATIONSHIP MAPPING ---");
            Student maria = new Student("Maria", "Jones", "maria@gmail.com", 21);

            StudentIdCard card = new StudentIdCard("123456789012345", maria);

            System.out.println("Saving StudentIdCard (with cascaded Student)...");
            studentIdCardRepository.save(card);

            System.out.println("Success! Relationship test finished execution.");
        };
    }
}