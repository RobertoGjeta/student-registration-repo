package com.course.student_registration.service;

import com.course.student_registration.entity.Role;
import com.course.student_registration.entity.User;
import com.course.student_registration.entity.dto.RolesInUser;

import java.util.List;
import java.util.UUID;

public interface UserService {

    List<RolesInUser> getAllUsers();
    User getUserByEmail(String email);
    void saveUser(User user);
User updateUser(UUID id,User user);
    void deleteUser(UUID id);

}
