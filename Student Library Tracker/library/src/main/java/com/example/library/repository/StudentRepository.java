//
// package com.example.library.repository;

// import java.util.List;

// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

// import com.example.library.entity.Student;

// @Repository
// public interface StudentRepository extends JpaRepository<Student, Long> {

//     // Find one student by name
//    // Optional<Student> findByName(String name);

//     // Find one student by email
//     //Optional<Student> findByEmail(String email);

//     // Find all students with a specific age
//    //List<Student> findByAge(Integer age);
//     List<Student> findByName(String name);
//     List<Student> findByNameContainingIgnoreCase(String name);
// }
// 
