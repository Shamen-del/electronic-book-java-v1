package com.example.demo.student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // 1. Find a unique student by their email
    Optional<Student> findStudentByEmail(String email);
    // 3. Find all students older that a certain age
    List<Student> findStudentsByAgeGreaterThan(Integer age);

    // Get a student by id
    Optional<Student> findStudentById(Long id);

    // --- NEW JPQL METHODS ---

    // 1. Selecting the full object (s)
    @Query("SELECT s FROM Student s WHERE s.email = ?1")
    Optional<Student> getStudentByEmailJPQL(String email);

    // 2. Selecting just a single column property (s.email)
    @Query("SELECT s.email FROM Student s WHERE s.firstName = ?1")
    List<String> getStudentEmailsByFirstNameJQPL(String firstName);

    // 3. Fetch a student and their courses together, bypassing LAZY loading safely
    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.enrollments e LEFT JOIN FETCH e.course WHERE s.id = ?1")
    Optional<Student> getStudentAndCoursesByIdJPQL(Long id);
}