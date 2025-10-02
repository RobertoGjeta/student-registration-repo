package com.course.student_registration.service.Impl;

import com.course.student_registration.entity.Role;
import com.course.student_registration.entity.Student;
import com.course.student_registration.entity.User;
import com.course.student_registration.entity.dto.RolesInUser;
import com.course.student_registration.repository.RoleRepository;
import com.course.student_registration.repository.StudentRepository;
import com.course.student_registration.repository.UserRepository;
import com.course.student_registration.service.StudentService;
import com.course.student_registration.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final StudentRepository studentRepository;
    private final StudentService studentService;
    private final RoleRepository roleRepository;

    @Override
    public List<RolesInUser> getAllUsers() {

        List<User> user = userRepository.findAll();
        List<RolesInUser> rolesInUsers = user.stream().map(u -> new RolesInUser(
                u.getId(),
                u.getEmail(),
                u.getPassword(),
                u.getRoles().stream().map(Role::getName).toList())
        ).toList();
        return rolesInUsers;
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new EntityNotFoundException("User with " + email + " not found"));
    }

    @Override
    @Transactional
    public void saveUser(User user) {

        User userToSave = new User(
                user.getId(),
                user.getEmail(),
                passwordEncoder.encode(user.getPassword()),
                null,
                user.getRoles()
        );
         userRepository.save(userToSave);
    }

    @Override
    @Transactional
    public User updateUser(UUID id, User user) {
        User userToUpdate = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));

        Role role = roleRepository.findByName("USER").orElseThrow(()-> new EntityNotFoundException("No such named role exists!"));

        userToUpdate.setEmail(user.getEmail());
        userToUpdate.setPassword(passwordEncoder.encode(user.getPassword()));
        if(userToUpdate.getStudent() != null) {
            userToUpdate.setRoles(List.of(role));
        }else{
            userToUpdate.setRoles(user.getRoles());
        }
        return userRepository.save(userToUpdate);
    }

    @Override
    @Transactional
    public void deleteUser(UUID id) {
        User user = userRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("User with " + id + " not found"));
        user.setRoles(null);
        if(user.getStudent() != null){
            Student student = studentRepository.findById(user.getStudent().getId()).orElseThrow(() -> new EntityNotFoundException("Student with " + id + " not found"));
            studentService.deleteStudent(student.getId());
        }
        userRepository.delete(user);
    }
}
