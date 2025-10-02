package com.course.student_registration.mapper.Impl;

import com.course.student_registration.entity.Course;
import com.course.student_registration.entity.dto.CourseDto;
import com.course.student_registration.mapper.CourseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
@RequiredArgsConstructor
public class CourseMapperImpl implements CourseMapper {
    @Override
    public CourseDto toDto(Course course) {
        return new CourseDto(
                course.getName(),
                course.getDescription(),
                course.getCredits()
        );
    }

    @Override
    public Course toEntity(CourseDto courseDto) {
        return new Course(
                null,
                courseDto.getCourseName(),
                courseDto.getCourseDescription(),
                courseDto.getCourseCredits(),
                null
        );
    }
}
