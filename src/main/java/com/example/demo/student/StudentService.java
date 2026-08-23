package com.example.demo.student;

import com.example.demo.dto.StudentResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Random;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentIdCardRepository studentIdCardRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository, StudentIdCardRepository studentIdCardRepository) {
        this.studentRepository = studentRepository;
        this.studentIdCardRepository = studentIdCardRepository;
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
            throw new IllegalStateException("Student's age must be between 18 and 23!");
        }

        if (Objects.equals(student.getFirstName(), student.getLastName())) {
            throw new IllegalStateException("First name and last name cannot be identical!");
        }

        StudentIdCard studentIdCard = new StudentIdCard();
        generateCardNumber(studentIdCard);
        studentIdCard.setStudent(student);
        student.setStudentIdCard(studentIdCard);

        studentRepository.save(student);
    }

    public void deleteStudent(Long studentId) {
        if (studentRepository.findById(studentId).isEmpty()) {
            throw new IllegalStateException("Student with id " + studentId + " does not exist!");
        }
        // Student's id card and enrollments are cascade-deleted automatically
        // (see cascade = CascadeType.ALL, orphanRemoval = true on Student).
        studentRepository.deleteById(studentId);
    }

    private void generateCardNumber(StudentIdCard studentIdCard) {
        Random random = new Random();
        int min = 10000; int max = 99999;
        String cardNumber = String.valueOf(random.nextInt(max - min + 1) + min);
        while (studentIdCardRepository.findByCardNumber(cardNumber).isPresent()) {
            cardNumber = String.valueOf(random.nextInt(max - min + 1) + min);
        }
        studentIdCard.setCardNumber(String.valueOf(cardNumber));
    }

    public StudentResponseDTO convertToDTO(Student student) {
        String cardNumber = student.getStudentIdCard().getCardNumber();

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
