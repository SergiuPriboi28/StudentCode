package com.example.student.repository;

import com.example.student.dtos.StudentDTO;
import com.example.student.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, String> {
    Optional<Student> findByUsername(String username);
    Optional<Student> findByUsernameOrEmail(String username, String email);
}
