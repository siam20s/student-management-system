package com.student.demo.service;

import com.student.demo.model.Student;
import com.student.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    // Get all students
    public List<Student> findAll() {
        return studentRepository.findAll();
    }
    
    // Find student by ID
    public Student findById(Long id) {
        return studentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found"));
    }
    
    // Save student
    public Student save(Student student) {
        return studentRepository.save(student);
    }
    
    // Delete student
    public void delete(Long id) {
        studentRepository.deleteById(id);
    }
    
    // Search students by name
    public List<Student> search(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            return findAll();
        }
        return studentRepository.findByFullNameContainingIgnoreCase(keyword);
    }
    
    // Get recent 5 students
    public List<Student> findRecentStudents(int limit) {
        return studentRepository.findTop5ByOrderByCreatedDateDesc();
    }
}