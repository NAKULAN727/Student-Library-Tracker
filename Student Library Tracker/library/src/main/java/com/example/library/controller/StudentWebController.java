/*
package com.example.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;  
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;

import com.example.library.entity.Student; 
import com.example.library.service.StudentService;

@Controller
@RequestMapping("/studentsweb")
public class StudentWebController {

    private final StudentService studentService;

    public StudentWebController(StudentService studentService) {
        this.studentService = studentService;
    }

    // READ - ALL
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "student"; // Thymeleaf template name
    }

    // CREATE - Show add form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student"; // Thymeleaf template name
    }

    // CREATE - Handle form submission
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        studentService.saveStudent(student);
        return "redirect:/studentsweb"; // Redirect to the list view
    }

    // UPDATE - Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentService.getStudentById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student Id:" + id));
        model.addAttribute("student", student);
        return "edit-student"; // Thymeleaf template name
    }

    // UPDATE - Handle form submission
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id,@ModelAttribute("student") Student updatedStudent)
    {
        studentService.updateStudent(id,updatedStudent);
        return "redirect:/studentsweb";
    }

    //DELETE
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/studentsweb"; // Redirect to the list view
    }
}
*/