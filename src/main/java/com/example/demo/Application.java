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
    CommandLineRunner commandLineRunner(StudentRepository studentRepository ,CourseRepository courseRepository){
        return args -> {
            Course introToOop = new Course("Intro to OOP", 4, null);
            Course advancedJava = new Course("Advanced Java", 6, introToOop);
            Course dataScience = new Course("Data Science & ML", 5, null);

            courseRepository.save(introToOop);
            courseRepository.save(advancedJava);
            courseRepository.save(dataScience);

            Student student = new Student("Sean", "Shamen", "sean@university.edu", 21);

            student.addCourse(advancedJava);
            student.addCourse(dataScience);

            studentRepository.save(student);

            System.out.println("--- FETCHING STUDENT FROM DATABASE ---");
            Student fetchedStudent = studentRepository.findById(1L).orElseThrow();

            System.out.println("Student Name: " + fetchedStudent.getFirstName());

            System.out.println("--- LOADING ENROLLED COURSES (LAZY TRIGGER) ---");
            fetchedStudent.getEnrolledCourses().forEach(course -> {
                System.out.println("Taking Course: " + course.getCourseName());
            });
        };
    }
}