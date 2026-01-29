package com.example.studentmanager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.studentmanager.model.User;
import com.example.studentmanager.repository.UserRepository;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Chỉ hiển thị trang Login
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Hiển thị trang Đăng ký
    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // Xử lý Đăng ký user mới
    @PostMapping("/save-user")
    public String saveUser(@ModelAttribute("user") User user) {
        // Mã hóa mật khẩu
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        // Mặc định quyền USER
        user.setRole("USER"); 
        
        userRepository.save(user);
        return "redirect:/login?success"; // Đăng ký xong chuyển về Login
    }
}