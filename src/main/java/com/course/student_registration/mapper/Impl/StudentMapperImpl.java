package com.course.student_registration.mapper.Impl;

import com.course.student_registration.entity.Student;
import com.course.student_registration.entity.dto.StudentDto;
import com.course.student_registration.mapper.StudentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class StudentMapperImpl implements StudentMapper {

    @Override
    public StudentDto toDto(Student student) {
        return new StudentDto(
                student.getName(),
                student.getEmail(),
                student.getPassword()
        );
    }

    @Override
    public Student toEntity(StudentDto studentDto) {
        Student student = Student.builder()
                .name(studentDto.getName())
                .email(studentDto.getEmail())
                .password(studentDto.getPassword())
                .build();
        return student;
    }
}
