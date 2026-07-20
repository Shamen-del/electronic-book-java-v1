package com.example.demo.semester;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SemesterService {
    private final SemesterRepository semesterRepository;

    public SemesterService(SemesterRepository semesterRepository) { this.semesterRepository = semesterRepository; }

    public List<Semester> getAllSemesters() {
        return semesterRepository.findAll();
    }

    public void addSemester(Semester semester) {
        if (semester.getStartDate().isAfter(semester.getEndDate()))
            throw new IllegalStateException("Starting date of the semester cannot be earlier than its ending date!");

        if (semester.getEndDate().isEqual(semester.getStartDate())) {
            throw new IllegalStateException("Starting date of the semester cannot equal to its ending date!");
        }
    }

    public List<Semester> getSemestersBySeason(Season season) {
        List<Integer> months = switch (season) {
            case FALL -> List.of(9, 10, 11, 12);
            case SPRING -> List.of(1, 2, 3, 4, 5);
            case SUMMER -> List.of(6, 7, 8);
        };
        return semesterRepository.getSemestersByMonths(months);
    }
}
