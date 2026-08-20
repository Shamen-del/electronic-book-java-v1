package com.example.demo.semester;

import com.example.demo.dto.SemesterRequestDTO;
import com.example.demo.dto.SemesterResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/semesters")
public class SemesterController {

    private final SemesterService semesterService;

    public SemesterController(SemesterService semesterService) {
        this.semesterService = semesterService;
    }

    // Endpoint: GET http://localhost:8080/api/v1/semesters
    @GetMapping
    public List<SemesterResponseDTO> getAllSemesters() {
        return semesterService.getAllSemesters().stream().map(this::convertToDTO).toList();
    }

    // Endpoint: GET http://localhost:8080/api/v1/semesters/season/{season}
    @GetMapping(path = "season/{season}")
    public List<SemesterResponseDTO> getBySeason(@PathVariable Season season) {
        return semesterService.getSemestersBySeason(season).stream().map(this::convertToDTO).toList();
    }

    // Endpoint: POST http://localhost:8080/api/v1/semesters
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addSemester(@RequestBody SemesterRequestDTO dto) {
        Semester semester = new Semester(dto.getStartDate(), dto.getEndDate());
        semesterService.addSemester(semester);
    }

    private SemesterResponseDTO convertToDTO(Semester semester) {
        return new SemesterResponseDTO(
                semester.getId(),
                semester.getName(),
                semester.getStartDate(),
                semester.getEndDate()
        );
    }
}
