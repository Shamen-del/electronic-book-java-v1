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
        return args -> {
            studentRepository.deleteAll();
            courseRepository.deleteAll();
            studentIdCardRepository.deleteAll();

            System.out.println("--- GENERATING TEST DATA ---");

            Course javaCourse = new Course("Intro to Java", 6, null);
            courseRepository.save(javaCourse);

            Student student = new Student("Alex", "Jones", "alex@example.com", 22);
            StudentIdCard studentIdCard = new StudentIdCard("13127", student);
            student.setStudentIdCard(studentIdCard);

            student.enrollInCourse(javaCourse, "A");

            studentRepository.save(student);

            System.out.println("--- FETCHING UPDATED DATA ---");

            // Fetch the student we just saved using its actual generated ID
            Student fetchedStudent = studentRepository.getStudentAndCoursesByIdJPQL(student.getId())
                    .orElseThrow(() -> new IllegalStateException("Student not found!"));

            System.out.println("Student: " + fetchedStudent.getFirstName());

            // Print out their courses and the grades from the bridge structure
            fetchedStudent.getEnrollments().forEach(enrollment -> {
                System.out.println("Course: " + enrollment.getCourse().getCourseName() +
                        " | Grade achieved: " + enrollment.getGrade() +
                        " | Enrolled on: " + enrollment.getEnrollmentTime());
            });
        };
    }
}