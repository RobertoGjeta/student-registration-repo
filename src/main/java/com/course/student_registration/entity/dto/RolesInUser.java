package com.course.student_registration.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RolesInUser {

    private UUID id;
    private String name;
    private String password;
    private List<String> roles;
}
