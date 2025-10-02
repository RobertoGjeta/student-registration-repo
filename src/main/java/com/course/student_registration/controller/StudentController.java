package com.course.student_registration.controller;

import com.course.student_registration.entity.Student;
import com.course.student_registration.entity.dto.CoursesInStudent;
import com.course.student_registration.entity.dto.StudentDto;
import com.course.student_registration.mapper.StudentMapper;
import com.course.student_registration.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final StudentMapper studentMapper;

    @GetMapping
    public ResponseEntity<List<CoursesInStudent>> getStudents() {
        List<CoursesInStudent> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    @GetMapping(path = "/student")
    public ResponseEntity<StudentDto> getStudent(@RequestParam String email) {
        Student student = studentService.getStudentByEmail(email);
        StudentDto studentDto = studentMapper.toDto(student);
        return ResponseEntity.ok(studentDto);
    }

    @PostMapping(path ="/add")
    public ResponseEntity<StudentDto> addStudent(@RequestBody StudentDto studentDto) {
        Student student = studentMapper.toEntity(studentDto);
        studentService.saveStudent(student);
        StudentDto studentToSave = studentMapper.toDto(student);
        return new ResponseEntity<>(studentToSave, HttpStatus.CREATED);
    }

    @PutMapping(path = "/update/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable UUID id, @RequestBody StudentDto studentDto) {
        Student student = studentService.updateStudent(id,studentMapper.toEntity(studentDto));
        StudentDto studentToSave = studentMapper.toDto(student);
        return new ResponseEntity<>(studentToSave, HttpStatus.OK);
    }

    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable UUID id) {
        studentService.deleteStudent(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping(path = "/register")
    public ResponseEntity<Void> registerStudent(@RequestParam UUID id, @RequestParam String courseName) {
        studentService.registerStudent(id, courseName);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping(path ="/unregister")
    public ResponseEntity<Void> unregisterStudent(@RequestParam UUID id, @RequestParam String courseName) {
        studentService.unregisterStudent(id, courseName);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
