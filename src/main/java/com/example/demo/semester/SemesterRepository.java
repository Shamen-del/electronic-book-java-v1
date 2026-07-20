package com.example.demo.semester;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface SemesterRepository extends JpaRepository<Semester, Long> {
    List<Semester> getSemestersByStartDate(LocalDateTime startDate);

    List<Semester> getSemestersByEndDate(LocalDateTime endDate);

    @Query("SELECT s FROM Semester s WHERE MONTH(s.startDate) IN ?1")
    List<Semester> getSemestersByMonths(List<Integer> months);
}
