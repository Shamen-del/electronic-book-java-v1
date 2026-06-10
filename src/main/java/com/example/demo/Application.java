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
    CommandLineRunner commandLineRunner(CourseRepository courseRepository){
        return args -> {
            Course introToProgramming = new Course("Intro to Programming", 6, null);

            courseRepository.save(introToProgramming);

            Course introToOop = new Course("Intro to Oop", 6, introToProgramming);

            courseRepository.save(introToOop);
        };
    }
}