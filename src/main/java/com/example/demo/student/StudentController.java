package com.example.demo.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/students")
public class StudentController {

    private StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Endpoint: GET http://localhost:8080/api/v1/students
    @GetMapping
    public List<Student> getStudents() { return studentService.getAllStudents(); }

    // Endpoint: GET http://localhost:8080/api/v1/students/{studentId}
    @GetMapping(path = "{studentId}")
    public Student getStudentById(@PathVariable("studentId") Long studentId) {
        return studentService.getStudentWithCourses(studentId);
    }

    // Endpoint: POST http://localhost:8080/api/v1/students
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void registerNewStudent(@RequestBody Student student) {
        studentService.addStudent(student);
    }
}
