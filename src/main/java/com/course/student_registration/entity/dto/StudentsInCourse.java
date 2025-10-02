package com.course.student_registration.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentsInCourse {
    private UUID id;
    private String name;
    private String description;
    private Double credits;
    private List<StudentDto> students;
}
