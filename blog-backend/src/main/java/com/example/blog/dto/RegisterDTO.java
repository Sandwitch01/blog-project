package com.example.blog.dto;

import lombok.Data;

/**
 * 用户注册DTO
 */
@Data
public class RegisterDTO {
    private String username;
    private String password;
    private String email;
}
