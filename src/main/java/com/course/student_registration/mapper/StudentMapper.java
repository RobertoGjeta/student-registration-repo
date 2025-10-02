package com.course.student_registration.mapper;

import com.course.student_registration.entity.Student;
import com.course.student_registration.entity.dto.StudentDto;

public interface StudentMapper {

    StudentDto toDto(Student student);

    Student toEntity(StudentDto studentDto);
}
