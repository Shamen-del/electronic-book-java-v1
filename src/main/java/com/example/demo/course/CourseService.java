package com.example.demo.course;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public void unassignTeacherFromAllCourses(Long teacherId) {
        List<Course> courses = courseRepository.getCourseTaughtByTeacherId(teacherId);
        for (Course course : courses) {
            course.setTeacher(null);
        }
        courseRepository.saveAll(courses);
    }
}
