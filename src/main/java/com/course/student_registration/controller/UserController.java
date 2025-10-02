package com.course.student_registration.controller;

import com.course.student_registration.entity.User;
import com.course.student_registration.entity.dto.RolesInUser;
import com.course.student_registration.entity.dto.UserDto;
import com.course.student_registration.mapper.UserMapper;
import com.course.student_registration.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping
    public ResponseEntity<List<RolesInUser>> getAllUser() {
        List<RolesInUser> users = userService.getAllUsers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping(path = "/user")
    public ResponseEntity<UserDto> getUser(@RequestParam String email) {
        User user = userService.getUserByEmail(email);
        UserDto userDto = userMapper.toDto(user);
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }

    @PostMapping(path = "/add")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        User user = userMapper.toEntity(userDto);
        userService.saveUser(user);
        UserDto newUserDto = userMapper.toDto(user);
        return new ResponseEntity<>(newUserDto, HttpStatus.CREATED);
    }

    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        userService.deleteUser(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping(path = "/update/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable UUID id, @RequestBody UserDto userDto) {
        User user = userMapper.toEntity(userDto);
        userService.updateUser(id, user);
        UserDto updatedUserDto = userMapper.toDto(user);
        return new ResponseEntity<>(updatedUserDto, HttpStatus.OK);
    }
}
