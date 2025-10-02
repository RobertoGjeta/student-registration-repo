package com.course.student_registration.service;

import com.course.student_registration.entity.Course;
import com.course.student_registration.entity.dto.StudentsInCourse;

import java.util.List;
import java.util.UUID;

public interface CourseService {
    List<StudentsInCourse> getAllCourses();
    Course getCourseByName(String courseName);
    void saveCourse(Course course);
    Course updateCourse(UUID courseId, Course course);
    void deleteCourse(UUID courseId);
}
