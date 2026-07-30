package com.example.demo.semester;

import org.springframework.stereotype.Service;
import java.util.List;

import static com.example.demo.semester.Season.*;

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

        Season season = switch(semester.getStartDate().getMonth().getValue()) {
            case 9, 10, 11, 12 -> FALL;
            case 1, 2, 3, 4, 5 -> SPRING;
            case 6, 7, 8 -> SUMMER;
            default ->
                    throw new IllegalStateException("Unexpected value: " + semester.getStartDate().getMonth().getValue());
        };

        boolean semesterExists = !semesterRepository.getSemesterByMonthYear(getMonthsBySeason(season), semester.getStartDate().getYear()).isEmpty();
        if (semesterExists)
            throw new IllegalStateException("Semester already exists!");
        else
            semesterRepository.save(semester);
    }

    public List<Semester> getSemestersBySeason(Season season) {
        List<Integer> months = switch (season) {
            case FALL -> List.of(9, 10, 11, 12);
            case SPRING -> List.of(1, 2, 3, 4, 5);
            case SUMMER -> List.of(6, 7, 8);
        };
        return semesterRepository.getSemestersByMonths(months);
    }

    private List<Integer> getMonthsBySeason(Season season) {
        List<Integer> months = null;
        switch(season) {
            case FALL -> months = List.of(9, 10, 11, 12);
            case SPRING -> months = List.of(1, 2, 3, 4, 5);
            case SUMMER -> months = List.of(6, 7, 8);
        }
        return months;
    }
}
