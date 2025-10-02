package com.course.student_registration.mapper.Impl;

import com.course.student_registration.entity.Role;
import com.course.student_registration.entity.dto.RoleDto;
import com.course.student_registration.mapper.RoleMapper;
import org.springframework.stereotype.Component;

@Component
public class RoleMapperImpl implements RoleMapper {
    @Override
    public RoleDto toDto(Role role) {
        return RoleDto.builder()
                .name(role.getName())
                .build();
    }

    @Override
    public Role toEntity(RoleDto roleDto) {
        return new Role(
                null,
                roleDto.getName(),
                null
        );
    }
}
