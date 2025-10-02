package com.course.student_registration.service.Impl;

import com.course.student_registration.entity.Course;
import com.course.student_registration.entity.Student;
import com.course.student_registration.entity.dto.StudentsInCourse;
import com.course.student_registration.mapper.StudentMapper;
import com.course.student_registration.repository.CourseRepository;
import com.course.student_registration.repository.StudentRepository;
import com.course.student_registration.service.CourseService;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public List<StudentsInCourse> getAllCourses() {
        List<Course> courses = courseRepository.findAll();
        List<StudentsInCourse> studentsInCourses = courses.stream().map(course -> new StudentsInCourse(
                        course.getId(),
                        course.getName(),
                        course.getDescription(),
                        course.getCredits(),
                        course.getStudents().stream().map(studentMapper::toDto).toList()
                )
        ).toList();
        return studentsInCourses;
    }

    @Override
    public Course getCourseByName(String courseName) {
        return courseRepository.findByName(courseName)
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));
    }

    @Override
    @Transactional
    public void saveCourse(Course course) {

        if (courseRepository.existsByName(course.getName()) && courseRepository.existsById(course.getId())) {
            throw new EntityExistsException("Course named " + course.getName() + " already exists");
        }

        List<Student> studentsOfCourse = studentRepository.findByCourse_Id(course.getId());

        Course courseToSave = Course.builder()
                .id(course.getId())
                .name(course.getName())
                .description(course.getDescription())
                .credits(course.getCredits())
                .students(studentsOfCourse)
                .build();
        courseRepository.save(courseToSave);
    }

    @Override
    @Transactional
    public Course updateCourse(UUID courseId, Course course) {
        if (!courseRepository.existsById(courseId)) {
            throw new EntityNotFoundException("Course with id " + courseId + " not found");
        }
        if (course.getName() == null || course.getName().isEmpty()) {
            throw new IllegalArgumentException("Course must have a name");
        }

        Course existingCourse = courseRepository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));

        existingCourse.setName(course.getName());
        existingCourse.setDescription(course.getDescription());
        existingCourse.setCredits(course.getCredits());

        return courseRepository.save(existingCourse);
    }

    @Override
    public void deleteCourse(UUID courseId) {
        courseRepository.deleteById(courseId);
    }
}