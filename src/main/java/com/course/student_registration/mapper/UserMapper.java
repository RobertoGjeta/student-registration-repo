package com.course.student_registration.mapper;

import com.course.student_registration.entity.User;
import com.course.student_registration.entity.dto.UserDto;

public interface UserMapper {

    UserDto toDto(User user);
    User toEntity(UserDto userDto);
}
