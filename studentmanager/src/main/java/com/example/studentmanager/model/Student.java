package com.example.studentmanager.model;

import jakarta.persistence.*; // Nếu dùng Spring Boot cũ (<3.0) thì sửa thành javax.persistence.*

@Entity 
@Table(name = "students")
public class Student {
    @Id
    private int id;
    private String name;
    private int age;
    private String email;
    
    // 1. Thêm thuộc tính giới tính (Khớp với cột 'gender' vừa tạo trong SQL)
    private String gender; 

    // --- Constructor rỗng (Bắt buộc phải có cho JPA) ---
    public Student() {} 

    // --- Constructor đầy đủ (Đã thêm tham số gender vào cuối) ---
    public Student(int id, String name, int age, String email, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.gender = gender; 
    }

    // --- Getters (Lấy dữ liệu) ---
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getEmail() { return email; }
    public String getGender() { return gender; } // Mới thêm

    // --- Setters (Cập nhật dữ liệu) ---
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setEmail(String email) { this.email = email; }
    public void setGender(String gender) { this.gender = gender; } // Mới thêm
}