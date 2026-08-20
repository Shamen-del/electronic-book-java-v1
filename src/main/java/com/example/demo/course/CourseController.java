package com.example.demo.course;

import com.example.demo.dto.CourseRequestDTO;
import com.example.demo.dto.CourseResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) { this.courseService = courseService; }

    @PatchMapping(path = "{courseId}/teacher")
    public void setTeacher(@PathVariable("courseId") Long id, @RequestParam("teacherId") Long teacherId) {
        courseService.setTeacher(id, teacherId);
    }

    @GetMapping
    public List<CourseResponseDTO> getAllCourses() {
        return courseService.getAllCourses().stream().map(courseService::convertToDTO).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addCourse(@RequestBody CourseRequestDTO dto) {
        courseService.addCourse(dto);
    }

    @DeleteMapping(path = "{courseId}")
    public void deleteCourse(@PathVariable Long courseId) {
        courseService.deleteCourse(courseId);
    }
}
