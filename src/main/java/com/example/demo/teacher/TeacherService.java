package com.example.demo.teacher;

import com.example.demo.dto.TeacherResponseDTO;
import com.example.demo.servicebridges.CourseTeacherService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final CourseTeacherService courseTeacherService;

    public TeacherService(
            TeacherRepository teacherRepository,
            CourseTeacherService courseTeacherService
    ) {
        this.teacherRepository = teacherRepository;
        this.courseTeacherService = courseTeacherService;
    }

    public void addTeacher(Teacher teacher) {
        if (teacher.getAge() < 18 | teacher.getAge() > 65)
            throw new IllegalStateException("Teacher's age must be between 18 and 65!");

        if (Objects.equals(teacher.getFirstName(), teacher.getLastName()))
            throw new IllegalStateException("First name and last name cannot be identical!");

        teacher.setActive(true);
        teacherRepository.save(teacher);
    }

    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id).orElseThrow(() -> new IllegalStateException("Teacher with the " + id + " ID does not exist!"));
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public void deleteTeacher(Long teacherId) {
        if(teacherRepository.findById(teacherId).isEmpty()) {
            throw new IllegalStateException("Teacher with the " + teacherId + " ID does not exist!");
        }
        courseTeacherService.unassignTeacherFromAllCourses(teacherId);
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
