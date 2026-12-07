package com.student.demo.service;

import com.student.demo.model.User;
import com.student.demo.model.Student;
import com.student.demo.repository.UserRepository;
import com.student.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudentRepository studentRepository;

    // REMOVED PasswordEncoder

    // ===== FIND METHODS =====
    
    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public Optional<User> findByResetToken(String token) {
        return userRepository.findByResetToken(token);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    // ===== SAVE METHODS =====
    
    public User save(User user) {
        return userRepository.save(user);
    }

    // ===== CHECK METHODS =====
    
    public boolean usernameExists(String username) {
        return userRepository.existsByUsername(username);
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    // ===== REGISTER STUDENT =====
    
    public User registerStudent(User user, Student student, MultipartFile photoFile) throws IOException {
        if (usernameExists(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (emailExists(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Store password as plain text (for testing only - DO NOT USE IN PRODUCTION!)
        user.setPassword(user.getPassword());  // NO ENCODING
        user.setEnabled(true);
        user.setCreatedDate(LocalDateTime.now());
        user.setStudent(student);

        if (photoFile != null && !photoFile.isEmpty()) {
            String photoUrl = savePhoto(photoFile);
            student.setPhotoUrl(photoUrl);
        }

        student.setCreatedDate(LocalDateTime.now());
        student.setEmail(user.getEmail());
        student.setFullName(user.getFullName());
        student.setPhone(user.getPhone());

        Student savedStudent = studentRepository.save(student);
        user.setStudent(savedStudent);

        User savedUser = userRepository.save(user);

        System.out.println("User registered: " + user.getUsername() + " - Email: " + user.getEmail());

        return savedUser;
    }

    // ===== PASSWORD RESET =====
    
    public boolean resetPassword(String email, String newPassword) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null) {
            user.setPassword(newPassword);  // NO ENCODING
            userRepository.save(user);
            return true;
        }
        return false;
    }

    public String generateResetToken(String email) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null) {
            String token = UUID.randomUUID().toString();
            user.setResetToken(token);
            user.setResetTokenExpiry(LocalDateTime.now().plusHours(24));
            userRepository.save(user);
            return token;
        }
        return null;
    }

    public boolean validateResetToken(String token) {
        Optional<User> userOpt = userRepository.findByResetToken(token);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getResetTokenExpiry() != null && 
                user.getResetTokenExpiry().isAfter(LocalDateTime.now())) {
                return true;
            }
        }
        return false;
    }

    // ===== PHOTO UPLOAD =====
    
    private String savePhoto(MultipartFile file) throws IOException {
        String uploadDir = "uploads/";
        Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String originalFilename = file.getOriginalFilename();
        String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFilename = UUID.randomUUID().toString() + fileExtension;

        Path filePath = uploadPath.resolve(newFilename);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        return "/uploads/" + newFilename;
    }
}