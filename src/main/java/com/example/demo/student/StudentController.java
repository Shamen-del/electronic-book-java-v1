package com.example.demo.student;

import com.example.demo.dto.StudentRegistrationRequestDTO;
import com.example.demo.dto.StudentResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/students")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Endpoint: GET http://localhost:8080/api/v1/students
    @GetMapping
    public List<StudentResponseDTO> getStudents() {
        return studentService.getAllStudents().stream().map(studentService::convertToDTO).toList();
    }

    // Endpoint: GET http://localhost:8080/api/v1/students/{studentId}
    @GetMapping(path = "{studentId}")
    public StudentResponseDTO getStudentById(@PathVariable("studentId") Long studentId) {
        Student student = studentService.getStudentWithCourses(studentId);
        return studentService.convertToDTO(student);
    }

    // Endpoint: POST http://localhost:8080/api/v1/students
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void registerNewStudent(@RequestBody StudentRegistrationRequestDTO request) {
        Student student = new Student(
                request.getFirstName(),
                request.getLastName(),
                request.getEmail(),
                request.getAge()
        );
        studentService.addStudent(student);
    }

    // Endpoint: DELETE http://localhost:8080/api/v1/students/{studentId}
    @DeleteMapping(path = "{studentId}")
    public void deleteStudent(@PathVariable("studentId") Long studentId) {
        studentService.deleteStudent(studentId);
    }
}
