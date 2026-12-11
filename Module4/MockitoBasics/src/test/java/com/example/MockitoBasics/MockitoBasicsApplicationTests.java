package com.example.MockitoBasics;

import com.example.MockitoBasics.Entity.Student;
import com.example.MockitoBasics.Repository.StudentRepo;
import com.example.MockitoBasics.Service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MockitoBasicsApplicationTests {

    @Mock
    private StudentRepo studentRepo;

    @InjectMocks
    private StudentService studentService;

    @Test
    void saveDelegatesToRepository() {
        Student student = new Student("Vivek", 25, "vivek@example.com", 101L);
        when(studentRepo.save(student)).thenReturn(student);

        Student savedStudent = studentService.save(student);

        assertSame(student, savedStudent);
        verify(studentRepo).save(student);
    }

    @Test
    void existsByEmailReturnsRepositoryResult() {
        Student student = new Student("Vivek", 25, "vivek@example.com", 101L);
        when(studentRepo.existsByEmail("vivek@example.com")).thenReturn(Optional.of(student));

        Optional<Student> result = studentService.existsByEmail("vivek@example.com");

        assertTrue(result.isPresent());
        assertSame(student, result.get());
        verify(studentRepo).existsByEmail("vivek@example.com");
    }

    @Test
    void deleteByIdReturnsRepositoryResult() {
        when(studentRepo.deleteById(101L)).thenReturn(true);

        boolean deleted = studentService.deleteById(101L);

        assertTrue(deleted);
        verify(studentRepo).deleteById(101L);
    }
}
