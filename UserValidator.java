package com.example.demo.validation;

import com.example.demo.dto.UserDto;
import com.example.demo.exception.BusinessException;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Thành phần chuyên biệt đảm nhận nhiệm vụ kiểm tra tính hợp lệ dữ liệu logic nghiệp vụ (Business Validation).
 * Giúp giải phóng tầng Service khỏi gánh nặng xử lý if-else kiểm tra phức tạp.
 */
@Component
@RequiredArgsConstructor
public class UserValidator {

    private final UserRepository userRepository;

    /**
     * Kiểm tra các ràng buộc nghiệp vụ khi tạo mới User.
     */
    public void validateUserCreation(UserDto userDto) {
        // Kiểm tra logic trùng lặp email trong hệ thống
        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new BusinessException("Địa chỉ email '" + userDto.getEmail() + "' đã được sử dụng trong hệ thống.");
        }
    }
}
