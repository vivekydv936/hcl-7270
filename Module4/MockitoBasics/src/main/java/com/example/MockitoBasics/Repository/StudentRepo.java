package com.example.MockitoBasics.Repository;

import com.example.MockitoBasics.Entity.Student;

import java.util.Optional;

public interface StudentRepo {

        Student save(Student student);
        Optional<Student> existsByEmail(String email);
        boolean deleteById(Long id);

}
