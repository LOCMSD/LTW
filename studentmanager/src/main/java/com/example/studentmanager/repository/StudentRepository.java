package com.example.studentmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.studentmanager.model.Student;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    // Tìm kiếm sinh viên có tên chứa từ khóa (tương tự LIKE %name% trong SQL)
    List<Student> findByNameContaining(String name);
}