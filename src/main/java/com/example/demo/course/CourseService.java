package com.example.demo.course;

import com.example.demo.dto.CourseRequestDTO;
import com.example.demo.dto.CourseResponseDTO;
import com.example.demo.servicebridges.CourseTeacherService;
import com.example.demo.teacher.Teacher;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public void addCourse(CourseRequestDTO dto) {
        Course prerequisite = dto.getCoursePrerequisiteId() != null
                ? courseRepository.findById(dto.getCoursePrerequisiteId()).orElseThrow(() -> new IllegalStateException("Prerequisite course does not exist!"))
                : null;

        Course course = new Course(dto.getCourseName(), dto.getCredits(), prerequisite);

        if (dto.getTeacherId() != null) {
            Teacher teacher = courseTeacherService.getTeacher(dto.getTeacherId());
            course.setTeacher(teacher);
        }

        courseRepository.save(course);
    }

    public CourseResponseDTO convertToDTO(Course course) {
        List<String> enrolledStudents = course.getStudents().stream()
                .map(s -> s.getFirstName() + " " + s.getLastName())
                .toList();

        Long prerequisiteId = course.getCoursePrerequisiteId() != null
                ? course.getCoursePrerequisiteId().getId()
                : null;

        Long teacherId = course.getTeacher() != null ? course.getTeacher().getId() : null;
        String teacherName = course.getTeacher() != null
                ? course.getTeacher().getFirstName() + " " + course.getTeacher().getLastName()
                : null;

        return new CourseResponseDTO(
                course.getId(),
                course.getCourseName(),
                course.getCredits(),
                prerequisiteId,
                enrolledStudents,
                teacherId,
                teacherName
        );
    }

    public void deleteCourse(Long courseId) {
        if (courseRepository.findById(courseId).isEmpty())
            throw new IllegalStateException("Course with id " + courseId + " does not exist!");
        courseRepository.deleteById(courseId);
    }
}
