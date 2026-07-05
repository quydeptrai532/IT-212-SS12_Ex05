package com.example.demo.exception;

/**
 * Ngoại lệ tùy chỉnh phục vụ cho các lỗi liên quan đến vi phạm quy tắc nghiệp vụ hệ thống.
 */
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
