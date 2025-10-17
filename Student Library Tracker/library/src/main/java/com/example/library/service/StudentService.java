/*
package com.example.library.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.library.entity.Student;
import com.example.library.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Create
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Read - by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Read - all
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Read - by name (case-insensitive, partial match)
    public List<Student> getStudentsByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    // Update
    public Student updateStudent(Long id, Student updatedStudent) {
        return studentRepository.findById(id)
            .map(student -> {
                student.setName(updatedStudent.getName());
                student.setAge(updatedStudent.getAge());
                student.setEmail(updatedStudent.getEmail());
                return studentRepository.save(student);
            })
            .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    }
    //partial update
    public Student partialUpdateStudent(Long id, Student partialStudent) {
        return studentRepository.findById(id)
            .map(student -> {
                if (partialStudent.getName() != null) {
                    student.setName(partialStudent.getName());
                }
                if (partialStudent.getAge() != 0) {
                    student.setAge(partialStudent.getAge());
                }
                if (partialStudent.getEmail() != null) {
                    student.setEmail(partialStudent.getEmail());
                }
                return studentRepository.save(student);
            })
            .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    }
    //delete
    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
*/