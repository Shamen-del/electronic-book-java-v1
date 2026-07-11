package com.example.demo.course;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "api/v1/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) { this.courseService = courseService; }

    @PatchMapping(path = "{courseId}/teacher")
    public void setTeacher(@PathVariable("courseId") Long id, @RequestParam("teacherId") Long teacherId) {
        courseService.setTeacher(id, teacherId);
    }
}
