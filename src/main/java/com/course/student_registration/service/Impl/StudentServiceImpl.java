package com.course.student_registration.service.Impl;

import com.course.student_registration.entity.Course;
import com.course.student_registration.entity.Role;
import com.course.student_registration.entity.Student;
import com.course.student_registration.entity.User;
import com.course.student_registration.entity.dto.CoursesInStudent;
import com.course.student_registration.mapper.CourseMapper;
import com.course.student_registration.repository.CourseRepository;
import com.course.student_registration.repository.RoleRepository;
import com.course.student_registration.repository.StudentRepository;
import com.course.student_registration.repository.UserRepository;
import com.course.student_registration.service.StudentService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final CourseMapper courseMapper;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<CoursesInStudent> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<CoursesInStudent> dto =  students.stream().map(student -> new CoursesInStudent(student.getId(),
                student.getName(),
                student.getEmail(),
                student.getEnrollmentDate(),
                student.getCourses().stream().map(courseMapper::toDto).toList()))
                .toList();
        return dto;
    }

    @Override
    public Student getStudentByEmail(String email) {
        return studentRepository.findStudentByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Student with email " + email + " not found"));
    }

    @Override
    @Transactional
    public void saveStudent(Student student) {

        User user = new User();

        Role role = roleRepository.findByName("USER")
                .orElseThrow(()-> new EntityNotFoundException("Role not found."));

        List<Role> roles = new ArrayList<>();
        roles.add(role);

        List<Course> myCourses = courseRepository.findByStudent_Id(student.getId());

        final LocalDateTime registrationTime = LocalDateTime.now();

        Student newStudent = Student.builder()
                .name(student.getName())
                .email(student.getEmail())
                .password(passwordEncoder.encode(student.getPassword()))
                .enrollmentDate(registrationTime)
                .courses(myCourses)
                .build();

        user.setId(newStudent.getId());
        user.setEmail(newStudent.getEmail());
        user.setPassword(newStudent.getPassword());
        user.setStudent(newStudent);
        user.setRoles(roles);

        newStudent.setUser(user);
        userRepository.save(user);
    }

    @Override
    @Transactional
    public Student updateStudent(UUID id, Student student) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student with id " + id + " not found"));

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());

        return studentRepository.save(existingStudent);
    }

    @Override
    @Transactional
    public void deleteStudent(UUID id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student with id " + id + " not found"));
        List<Course> myCourses = courseRepository.findAll();
        for(Course course : myCourses) {
            course.getStudents().remove(student);
        }
        student.getCourses().clear();

        User user = student.getUser();
        user.setStudent(null);
        studentRepository.deleteById(id);
        userRepository.delete(user);

    }

    @Override
    @Transactional
    public void registerStudent(UUID id, String courseName) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student with id " + id + " not found"));
        Course courseToRegister = courseRepository.findByName(courseName)
                .orElseThrow(() -> new EntityNotFoundException("Course with name " + courseName + " not found"));


        if(courseToRegister.getStudents().contains(student)){
            throw new IllegalArgumentException(student.getEmail()+" already is registered in this course!");
        }

        courseToRegister.getStudents().add(student);

        student.getCourses().add(courseToRegister);
        studentRepository.save(student);
        courseRepository.save(courseToRegister);
    }

    @Override
    @Transactional
    public void unregisterStudent(UUID id, String courseName) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student with id " + id + " not found"));
        Course courseToUnregister = courseRepository.findByName(courseName)
                .orElseThrow(() -> new EntityNotFoundException("Course with name " + courseName + " not found"));

        if(!courseToUnregister.getStudents().contains(student)){
            throw new IllegalArgumentException(student.getEmail()+"  isn't registered in this course!");
        }

        courseToUnregister.getStudents().remove(student);
        student.getCourses().remove(courseToUnregister);
        studentRepository.save(student);
        courseRepository.save(courseToUnregister);
    }


}
