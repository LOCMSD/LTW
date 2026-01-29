package com.example.studentmanager.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.studentmanager.model.User;
import com.example.studentmanager.repository.UserRepository;

import org.springframework.security.core.userdetails.User.UserBuilder;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // In ra màn hình Console để kiểm tra xem code có chạy vào đây không
        System.out.println("LOG: Đang kiểm tra đăng nhập cho user: " + username);

        User user = userRepository.findByUsername(username);
        
        if (user == null) {
            System.out.println("LOG: Không tìm thấy user này trong Database!");
            throw new UsernameNotFoundException("User not found");
        }

        System.out.println("LOG: Tìm thấy User. Đang kiểm tra mật khẩu...");
        
        UserBuilder builder = org.springframework.security.core.userdetails.User.withUsername(username);
        builder.password(user.getPassword());
        builder.roles(user.getRole());
        
        return builder.build();
    }
}