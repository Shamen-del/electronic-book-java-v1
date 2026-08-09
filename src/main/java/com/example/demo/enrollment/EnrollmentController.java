package com.example.demo.enrollment;

import com.example.demo.dto.EnrollmentRequestDTO;
import com.example.demo.dto.EnrollmentResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) { this.enrollmentService = enrollmentService; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void enrollStudent(@RequestBody EnrollmentRequestDTO dto) {
        enrollmentService.enrollStudent(dto.getStudentId(), dto.getCourseId(), dto.getSemesterId());
    }

    @PatchMapping(path = "{enrollmentId}/grade")
    public void setGrade(@PathVariable Long enrollmentId, @RequestParam String grade) {
        enrollmentService.setGrade(enrollmentId, grade);
    }

    @GetMapping(path = "student/{studentId}")
    public List<EnrollmentResponseDTO> getByStudent(@PathVariable Long studentId) {
        return enrollmentService.getEnrollmentsByStudent(studentId).stream()
                .map(enrollmentService::convertToDTO).toList();
    }

    @DeleteMapping(path = "{enrollmentId}")
    public void deleteEnrollment(@PathVariable Long enrollmentId) {
        enrollmentService.deleteEnrollment(enrollmentId);
    }
}
