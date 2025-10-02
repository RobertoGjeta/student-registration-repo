package com.course.student_registration.mapper.Impl;

import com.course.student_registration.entity.Role;
import com.course.student_registration.entity.User;
import com.course.student_registration.entity.dto.UserDto;
import com.course.student_registration.mapper.UserMapper;
import com.course.student_registration.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class UserMapperImpl implements UserMapper {

    private final RoleRepository roleRepository;

    @Override
    public UserDto toDto(User user) {
        String role = user.getRoles().get(0).getName();
       return new UserDto(
               user.getEmail(),
               user.getPassword(),
               role);
//               .password(user.getPassword())
//               .roleName(role)
//               .build();
    }

    @Override
    public User toEntity(UserDto userDto) {
       // List<Role> roleEntities = new ArrayList<>();

            Role role = roleRepository.findByName(userDto.getRoleName())
                    .orElseThrow(() -> new RuntimeException("Role not found"));
           // roleEntities.add(role);


        return new User(
                null,
                userDto.getEmail(),
                userDto.getPassword(),
                null,
                List.of(role)

        );

//         User user = User.builder()
//                 .email(userDto.getEmail())
//                 .password(userDto.getPassword())
//                 .roles(List.of(role))
//                 .build();
//
//               return user;

    }
}
