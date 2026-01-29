package com.example.studentmanager.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher; // <--- Import quan trọng

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests((requests) -> requests
                // Cho phép truy cập không cần đăng nhập vào các trang này
                .requestMatchers("/register", "/save-user", "/login", "/css/**", "/js/**").permitAll()
                
                // Tất cả các trang khác (như /students) đều phải đăng nhập
                .anyRequest().authenticated()
            )
            .formLogin((form) -> form
                .loginPage("/login")             
                .loginProcessingUrl("/login")    
                .defaultSuccessUrl("/students", true) 
                .permitAll()
            )
            .logout((logout) -> logout
                // CẤU HÌNH SỬA LỖI 403 TẠI ĐÂY:
                // Cho phép logout bằng cả phương thức GET (link thường) và POST (form)
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout")) 
                
                .logoutSuccessUrl("/login?logout") // Logout xong quay về trang login
                .permitAll()
            );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}