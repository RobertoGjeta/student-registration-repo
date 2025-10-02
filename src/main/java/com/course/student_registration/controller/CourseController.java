package com.course.student_registration.controller;

import com.course.student_registration.entity.Course;
import com.course.student_registration.entity.dto.CourseDto;
import com.course.student_registration.entity.dto.StudentsInCourse;
import com.course.student_registration.mapper.CourseMapper;
import com.course.student_registration.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;
    private final CourseMapper courseMapper;

    @GetMapping
    public ResponseEntity<List<StudentsInCourse>> getAllCourses() {
        List<StudentsInCourse> courses = courseService.getAllCourses();
        return ResponseEntity.ok(courses);
    }

    @GetMapping(path = "/course")
    public ResponseEntity<CourseDto> getCourse(@RequestParam String courseName) {
        Course course = courseService.getCourseByName(courseName);
        CourseDto courseDto = courseMapper.toDto(course);
        return ResponseEntity.ok(courseDto);
    }

    @PostMapping(path = "/add")
    public ResponseEntity<CourseDto> addCourse(@RequestBody CourseDto courseDto) {
        Course course = courseMapper.toEntity(courseDto);
        courseService.saveCourse(course);
        CourseDto courseDtoSaved = courseMapper.toDto(course);
        return new ResponseEntity<>(courseDtoSaved, HttpStatus.CREATED);
    }

    @PutMapping(path = "/update/{courseId}")
    public ResponseEntity<CourseDto> updateCourse(@RequestBody CourseDto courseDto, @PathVariable UUID courseId) {
        Course updatedCourse = courseService.updateCourse(courseId, courseMapper.toEntity(courseDto));
        CourseDto courseDtoToUpdate = courseMapper.toDto(updatedCourse);
        return new ResponseEntity<>(courseDtoToUpdate, HttpStatus.OK);
    }

    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable UUID id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}
