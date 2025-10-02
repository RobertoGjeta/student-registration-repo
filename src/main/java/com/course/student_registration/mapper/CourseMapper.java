package com.course.student_registration.mapper;

import com.course.student_registration.entity.Course;
import com.course.student_registration.entity.dto.CourseDto;

public interface CourseMapper {

     CourseDto toDto(Course course);

     Course toEntity(CourseDto courseDto);
}
