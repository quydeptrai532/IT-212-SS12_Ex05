package com.example.demo.service;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.validation.UserValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * PHIÊN BẢN MỚI - ĐÃ REFACTOR SẠCH SẼ THEO CHUẨN CLEAN CODE VÀ SOLID
 */
@Slf4j
@Service
@RequiredArgsConstructor // Áp dụng Constructor Injection thay thế Field Injection vi phạm quy chuẩn
public class UserService {

    private final UserRepository userRepository;
    private final UserValidator userValidator; // Ủy thác nghiệp vụ validation cho lớp chuyên biệt

    @Transactional
    public User createUser(UserDto userDto) {
        log.info("Bắt đầu quy trình xử lý nghiệp vụ tạo mới User với Email: {}", userDto.getEmail());

        // 1. Thực hiện kiểm tra ràng buộc dữ liệu đầu vào (Tách lớp Validation)
        userValidator.validateUserCreation(userDto);

        // 2. Thực hiện Business Logic cốt lõi một cách đơn nhiệm
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword()); // Note: Các bước tiếp theo sẽ bổ sung PasswordEncoder
        
        User savedUser = userRepository.save(user);
        
        log.info("Quy trình tạo mới User hoàn tất thành công. Generated ID: {}", savedUser.getId());
        return savedUser;
    }
}
