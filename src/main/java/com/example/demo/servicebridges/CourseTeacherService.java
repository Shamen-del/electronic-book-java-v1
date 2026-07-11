package com.example.demo.servicebridges;

import com.example.demo.course.Course;
import com.example.demo.course.CourseRepository;
import com.example.demo.teacher.Teacher;
import com.example.demo.teacher.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseTeacherService {
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    @Autowired
    public CourseTeacherService(
            CourseRepository courseRepository,
            TeacherRepository teacherRepository
    ) {
        this.courseRepository = courseRepository;
        this.teacherRepository = teacherRepository;
    }

    public Teacher getTeacher(Long teacherId) {
        return teacherRepository.findById(teacherId).orElseThrow(() -> new IllegalStateException("Teacher with the " + teacherId + " ID does not exist!"));
    }

    public void unassignTeacherFromAllCourses(Long teacherId) {
        List<Course> courses = courseRepository.getCourseTaughtByTeacherId(teacherId);
        for (Course course : courses) {
            course.setTeacher(null);
        }
        courseRepository.saveAll(courses);
    }
}
