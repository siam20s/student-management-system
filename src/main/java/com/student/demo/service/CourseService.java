package com.student.demo.service;

import com.student.demo.model.Course;
import com.student.demo.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    
    @Autowired
    private CourseRepository courseRepository;
    
    public List<Course> findAll() {
        return courseRepository.findAll();
    }
    
    public Course findById(Long id) {
        return courseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Course not found"));
    }
    
    public Course save(Course course) {
        return courseRepository.save(course);
    }
    
    public void delete(Long id) {
        courseRepository.deleteById(id);
    }
}