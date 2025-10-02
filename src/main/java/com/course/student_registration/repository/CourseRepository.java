package com.course.student_registration.repository;

import com.course.student_registration.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CourseRepository extends JpaRepository<Course, UUID> {
    Optional<Course> findByName(String name);
    boolean existsByName(String name);

    @Query("SELECT c FROM Course c JOIN c.students s WHERE s.id = :id")
    List<Course> findByStudent_Id(UUID id);
}
