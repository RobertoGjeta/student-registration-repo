package com.course.student_registration.repository;

import com.course.student_registration.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentRepository extends JpaRepository<Student, UUID> {
    Optional<Student> findStudentByEmail(String email);
    boolean existsByEmail(String email);

    @Query("SELECT s FROM Student s JOIN s.courses c WHERE c.id = :id")
    List<Student> findByCourse_Id(UUID id);
}
