package com.example.demo.course;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> getCourseByCourseName(String courseName);

    @Query("SELECT c FROM Course c WHERE c.teacher.id = ?1")
    List<Course> getCourseTaughtByTeacherId(Long id);


}