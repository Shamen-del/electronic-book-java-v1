package com.example.demo.course;

import com.example.demo.servicebridges.CourseTeacherService;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final CourseTeacherService courseTeacherService;

    public CourseService(CourseRepository courseRepository,
                         CourseTeacherService courseTeacherService
    ) {
        this.courseRepository = courseRepository;
        this.courseTeacherService = courseTeacherService;
    }

    public void setTeacher(Long id, Long teacherId) {
        Course course = courseRepository.findById(id).orElseThrow(() -> new IllegalStateException("Course with the " + id + " ID does not exist!"));
        course.setTeacher(courseTeacherService.getTeacher(teacherId));
        courseRepository.save(course);
    }
}
