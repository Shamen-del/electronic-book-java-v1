package com.example.demo.teacher;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    Optional<Teacher> findTeacherByEmail(String email);

    Optional<Teacher> findTeacherById(Long id);

    @Query("SELECT t FROM Teacher t WHERE t.active = ?1")
    List<Teacher> findTeacherByActivityTrue(boolean isActive);
}
