package com.course.student_registration.repository;

import com.course.student_registration.entity.Role;
import com.course.student_registration.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RoleRepository extends JpaRepository<Role, UUID> {
    Optional<Role> findByName(String name);
    @Query("SELECT r FROM Role r JOIN r.users u WHERE u.id = :id")
    List<Role> findByUser_Id(UUID id);
}
