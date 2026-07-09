package com.example.demo.teacher;

import com.example.demo.course.CourseService;
import com.example.demo.dto.TeacherResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final CourseService courseService;

    public TeacherService(TeacherRepository teacherRepository,CourseService courseService) {
        this.teacherRepository = teacherRepository;
        this.courseService = courseService;
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public void deleteTeacher(Long teacherId) {
        if(teacherRepository.findById(teacherId).isEmpty()) {
            throw new IllegalStateException("Teacher with the " + teacherId + " ID does not exist!");
        }
        courseService.unassignTeacherFromAllCourses(teacherId);
        teacherRepository.deleteById(teacherId);
    }

    public List<Teacher> getActiveTeachers() {
        return teacherRepository.findTeacherByActivity(true);
    }

    public List<Teacher> getInactiveTeachers() {
        return teacherRepository.findTeacherByActivity(false);
    }

    public TeacherResponseDTO convertToDTO(Teacher teacher) {
        return new TeacherResponseDTO(teacher.getId(), teacher.getFirstName(), teacher.getLastName(), teacher.getEmail(), teacher.getAge(), teacher.isActive());
    }
}
