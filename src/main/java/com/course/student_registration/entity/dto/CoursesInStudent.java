package com.course.student_registration.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CoursesInStudent {
    private UUID id;
    private String name;
    private String email;
    private LocalDateTime registrationDate;
    private List<CourseDto> courses;
}
