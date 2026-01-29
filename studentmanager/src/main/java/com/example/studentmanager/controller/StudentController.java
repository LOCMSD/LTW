package com.example.studentmanager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*; // Import đầy đủ các annotation

import com.example.studentmanager.model.Student;
import com.example.studentmanager.service.StudentService;

import java.util.List;

@Controller
public class StudentController {
    @Autowired
    private StudentService service;

    // --- 1. HIỂN THỊ DANH SÁCH & TÌM KIẾM ---
    @GetMapping("/students")
    public String listStudents(Model model, @RequestParam(required = false) String keyword) {
        List<Student> list = service.getAllStudents(keyword);
        model.addAttribute("students", list);
        model.addAttribute("keyword", keyword);
        return "students";
    }

    // --- 2. XEM CHI TIẾT ---
    @GetMapping("/students/detail/{id}")
    public String viewStudentDetail(@PathVariable int id, Model model) {
        Student s = service.getStudentById(id);
        if (s == null) return "redirect:/students";
        model.addAttribute("student", s);
        return "student-detail";
    }

    // --- 3. MỞ FORM THÊM MỚI ---
    @GetMapping("/students/new")
    public String showNewForm(Model model) {
        Student student = new Student();
        model.addAttribute("student", student);
        return "student-form"; // Trả về file giao diện Form
    }

    // --- 4. MỞ FORM SỬA (Lấy dữ liệu cũ đổ vào form) ---
    @GetMapping("/students/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Student s = service.getStudentById(id);
        if (s == null) return "redirect:/students"; // Không tìm thấy thì quay về
        
        model.addAttribute("student", s);
        return "student-form"; // Dùng chung form với thêm mới
    }

    // --- 5. XỬ LÝ LƯU (Khi bấm nút Submit trên form) ---
    @PostMapping("/students/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        service.saveStudent(student);
        return "redirect:/students"; // Lưu xong quay về danh sách
    }

    // --- 6. XÓA SINH VIÊN ---
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        service.deleteStudent(id);
        return "redirect:/students";
    }
}