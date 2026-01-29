package com.example.studentmanager.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmanager.model.Student;
import com.example.studentmanager.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repo;

    // 1. Lấy danh sách (có tìm kiếm)
    public List<Student> getAllStudents(String keyword) {
        if (keyword != null) {
            return repo.findByNameContaining(keyword);
        }
        return repo.findAll();
    }

    // 2. Lấy chi tiết 1 sinh viên (để xem hoặc sửa)
    public Student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    // 3. Lưu sinh viên (Dùng chung cho cả Thêm mới và Cập nhật)
    public void saveStudent(Student student) {
        repo.save(student); 
        // Cơ chế của JPA: Nếu student có ID -> Nó tự hiểu là Update. Nếu không có ID -> Nó tự hiểu là Insert.
    }

    // 4. Xóa sinh viên
    public void deleteStudent(int id) {
        repo.deleteById(id);
    }
}