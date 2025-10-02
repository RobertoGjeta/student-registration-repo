package com.course.student_registration.mapper;

import com.course.student_registration.entity.Role;
import com.course.student_registration.entity.dto.RoleDto;

public interface RoleMapper {

    RoleDto toDto(Role role);
    Role toEntity(RoleDto roleDto);
}
