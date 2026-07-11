package com.example.demo.teacher;

import com.example.demo.dto.TeacherRegistrationRequestDTO;
import com.example.demo.dto.TeacherResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/teachers")
public class TeacherController {
    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) { this.teacherService = teacherService; }

    @GetMapping
    public List<TeacherResponseDTO> getAllTeachers() {
        return teacherService.getAllTeachers().stream().map(teacherService::convertToDTO).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addTeacher(@RequestBody TeacherRegistrationRequestDTO teacherRegistrationRequestDTO) {
        Teacher teacher = new Teacher(
                teacherRegistrationRequestDTO.getFirstName(),
                teacherRegistrationRequestDTO.getLastName(),
                teacherRegistrationRequestDTO.getEmail(),
                teacherRegistrationRequestDTO.getAge()
        );
        teacherService.addTeacher(teacher);
    }

    @DeleteMapping(path = "{teacherId}")
    public void removeTeacher(@PathVariable("teacherId") Long id) {
        teacherService.deleteTeacher(id);
    }
}
