package com.example.MockitoBasics.Service;

import com.example.MockitoBasics.Entity.Student;
import com.example.MockitoBasics.Repository.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public Student save(Student student) {
        return studentRepo.save(student);
    }

    public Optional<Student> existsByEmail(String email) {
        return studentRepo.existsByEmail(email);
    }

    public boolean deleteById(Long id) {
        return studentRepo.deleteById(id);
    }
}
