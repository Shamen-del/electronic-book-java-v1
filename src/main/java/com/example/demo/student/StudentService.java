package com.example.demo.student;

import com.example.demo.dto.StudentResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() { return studentRepository.findAll(); }

    public Student getStudentWithCourses(Long studentId) {
        return studentRepository.getStudentAndCoursesByIdJPQL(studentId)
                .orElseThrow(() -> new IllegalStateException(
                        "Student with id " + studentId + " does not exist"
                ));
    }

    public void addStudent(Student student) {
        if (student.getAge() < 18 || student.getAge() > 23) {
            throw new IllegalStateException("Student age must be between 18 and 23!");
        }

        if (Objects.equals(student.getFirstName(), student.getLastName())) {
            throw new IllegalStateException("First name and last name cannot be identical!");
        }

        if (student.getStudentIdCard() == null ||
                student.getStudentIdCard().getCardNumber() == null ||
                student.getStudentIdCard().getCardNumber().isBlank()) {

            throw new IllegalStateException("Registration failed: A valid Student ID Card number must be provided!");
        }

        StudentIdCard studentIdCard = student.getStudentIdCard();
        studentIdCard.setStudent(student);

        studentRepository.save(student);
    }

    public StudentResponseDTO convertToDTO(Student student) {
        String cardNumber = (student.getStudentIdCard() != null) ?
                student.getStudentIdCard().getCardNumber() :
                "Student has no ID";

        List<String> enrolledCourses = student.getEnrollments().stream().map(enrollment -> enrollment.getCourse().getCourseName()).toList();

        return new StudentResponseDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getAge(),
                cardNumber,
                enrolledCourses
        );
    }
}