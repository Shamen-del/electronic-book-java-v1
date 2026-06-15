package com.example.demo;

import com.example.demo.student.Student;
import com.example.demo.student.StudentRepository;
import com.example.demo.student.StudentIdCard;
import com.example.demo.student.StudentIdCardRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.transaction.Transactional;
import java.util.List;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    @Transactional
    CommandLineRunner commandLineRunner(StudentRepository studentRepository, StudentIdCardRepository studentIdCardRepository, CourseRepository courseRepository) {
        return args -> {System.out.println("--- FETCHING UPDATED DATA ---");
            Student fetchedStudent = studentRepository.getStudentAndCoursesByIdJPQL(5L)
                    .orElseThrow(() -> new IllegalStateException("Student not found!"));

            fetchedStudent.getEnrolledCourses().forEach(course -> {
                System.out.println("Safely loaded course from bridge table: " + course.getCourseName());
            });
        };
    }
}