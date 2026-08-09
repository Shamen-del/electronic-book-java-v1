package com.example.demo.enrollment;

import com.example.demo.course.*;
import com.example.demo.dto.EnrollmentResponseDTO;
import com.example.demo.semester.*;
import com.example.demo.student.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final SemesterRepository semesterRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentRepository studentRepository,
                             CourseRepository courseRepository, SemesterRepository semesterRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.semesterRepository = semesterRepository;
    }

    public void enrollStudent(Long studentId, Long courseId, Long semesterId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalStateException("Student with id " + studentId + " does not exist!"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalStateException("Course with id " + courseId + " does not exist!"));
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new IllegalStateException("Semester with id " + semesterId + " does not exist!"));

        Enrollment enrollment = new Enrollment(student, course, semester, LocalDateTime.now(), null);
        enrollmentRepository.save(enrollment);
    }

    public void setGrade(Long enrollmentId, String grade) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new IllegalStateException("Enrollment with id " + enrollmentId + " does not exist!"));

        enrollment.setGrade(grade);
        enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public void deleteEnrollment(Long enrollmentId) {
        if (enrollmentRepository.findById(enrollmentId).isEmpty()) {
            throw new IllegalStateException("Enrollment with id " + enrollmentId + " does not exist!");
        }
        enrollmentRepository.deleteById(enrollmentId);
    }

    public EnrollmentResponseDTO convertToDTO(Enrollment e) {
        return new EnrollmentResponseDTO(
                e.getId(),
                e.getStudent().getFirstName() + " " + e.getStudent().getLastName(),
                e.getCourse().getCourseName(),
                e.getSemester().getName(),
                e.getGrade(),
                e.getEnrollmentTime()
        );
    }
}
