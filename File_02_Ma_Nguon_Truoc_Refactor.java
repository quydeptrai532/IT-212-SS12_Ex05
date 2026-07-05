package com.example.demo.service;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * PHIÊN BẢN CŨ (BÀI TẬP 03) - CHƯA REFACTOR
 * * Code Smells & Vấn đề tồn tại:
 * 1. Vi phạm nguyên lý Single Responsibility Principle (SRP): Lớp Service vừa phải làm nhiệm vụ
 * validate dữ liệu đầu vào, vừa xử lý logic nghiệp vụ lưu trữ.
 * 2. Sử dụng Field Injection (@Autowired trên thuộc tính): Gây khó khăn khi viết Unit Test độc lập
 * (phải khởi tạo Spring Context hoặc dùng Reflection).
 * 3. Sử dụng System.out.println(): Ghi log thủ công, gây nghẽn luồng (I/O blocking), không có cấu trúc,
 * không phân cấp độ log (INFO/WARN/ERROR) và không thể cấu hình xuất file.
 * 4. Ném ngoại lệ chung chung (RuntimeException): Không phân biệt được lỗi do dữ liệu người dùng gửi lên
 * (400 Bad Request) hay lỗi hệ thống (500 Internal Server Error).
 * 5. Thiếu Global Exception Handler: Client nhận về trang lỗi mặc định của Whitelabel Error Page 
 * hoặc cấu trúc lỗi loằng ngoằng, mất an toàn bảo mật (lộ Stack Trace).
 */
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(UserDto userDto) {
        // Ghi log sai quy chuẩn
        System.out.println("Bắt đầu tạo user: " + userDto.getUsername());

        // Logic validation lộn xộn trong tầng Service
        if (userDto.getUsername() == null || userDto.getUsername().isEmpty()) {
            System.out.println("Lỗi: Username trống!");
            throw new RuntimeException("Username không được để trống");
        }
        if (userDto.getEmail() == null || !userDto.getEmail().contains("@")) {
            System.out.println("Lỗi: Email sai định dạng!");
            throw new RuntimeException("Email không hợp lệ");
        }
        if (userRepository.existsByEmail(userDto.getEmail())) {
            System.out.println("Lỗi: Email đã tồn tại!");
            throw new RuntimeException("Email đã được sử dụng trong hệ thống");
        }

        // Logic nghiệp vụ chính
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword()); // Nợ kỹ thuật: Chưa mã hóa password bảo mật
        
        User savedUser = userRepository.save(user);
        
        System.out.println("Tạo user thành công với ID: " + savedUser.getId());
        return savedUser;
    }
}
