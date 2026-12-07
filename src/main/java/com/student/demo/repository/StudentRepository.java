package com.student.demo.repository;

import com.student.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
    // Simple search by full name
    List<Student> findByFullNameContainingIgnoreCase(String fullName);
    
    // Get recent students
    List<Student> findTop5ByOrderByCreatedDateDesc();
}