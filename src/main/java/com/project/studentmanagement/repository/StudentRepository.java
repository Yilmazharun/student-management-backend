package com.project.studentmanagement.repository;

import com.project.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
    // Find student by email
    Optional<Student> findByEmail(String email);
    
    // Find students by first name
    List<Student> findByFirstNameContainingIgnoreCase(String firstName);
    
    // Find students by last name
    List<Student> findByLastNameContainingIgnoreCase(String lastName);
    
    // Find students by course
    List<Student> findByCourse(String course);
    
    // Find students by status
    List<Student> findByStatus(Student.Status status);
    
    // Check if email exists
    boolean existsByEmail(String email);
}