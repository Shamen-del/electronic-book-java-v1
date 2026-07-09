package com.example.demo;

import com.example.demo.course.Course;
import com.example.demo.course.CourseRepository;
import com.example.demo.student.*;
import com.example.demo.teacher.Teacher;
import com.example.demo.teacher.TeacherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.transaction.Transactional;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    @Transactional
    CommandLineRunner commandLineRunner(StudentRepository studentRepository,
                                        StudentIdCardRepository studentIdCardRepository,
                                        CourseRepository courseRepository,
                                        TeacherRepository teacherRepository) {
        return args -> {
            studentRepository.deleteAll();
            courseRepository.deleteAll();
            studentIdCardRepository.deleteAll();
            teacherRepository.deleteAll();

            System.out.println("--- GENERATING TEST DATA ---");

            Course javaCourse = new Course("Intro to Java", 6, null);
            courseRepository.save(javaCourse);

            Student student = new Student("Alex", "Jones", "alex@example.com", 22);
            StudentIdCard studentIdCard = new StudentIdCard("13127", student);
            student.setStudentIdCard(studentIdCard);

            student.enrollInCourse(javaCourse, "A");

            studentRepository.save(student);

            Teacher bestTeacher = new Teacher("Shamen", "Kalmurzaev", "shamenkhalmurzaev@gmail.com", 19, true);
            teacherRepository.save(bestTeacher);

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