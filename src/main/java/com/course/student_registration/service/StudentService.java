package com.course.student_registration.service;

import com.course.student_registration.entity.Course;
import com.course.student_registration.entity.Student;
import com.course.student_registration.entity.dto.CoursesInStudent;

import java.util.List;
import java.util.UUID;

public interface StudentService {
    List<CoursesInStudent> getAllStudents();
    Student getStudentByEmail(String email);
    void saveStudent(Student student);
    Student updateStudent(UUID id, Student student);
    void deleteStudent(UUID id);
    void registerStudent(UUID id, String courseName);
    void unregisterStudent(UUID id, String courseName);
}
