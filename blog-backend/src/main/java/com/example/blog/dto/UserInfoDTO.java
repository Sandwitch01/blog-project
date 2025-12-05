package com.example.blog.dto;

import lombok.Data;

/**
 * 用户信息DTO
 */
@Data
public class UserInfoDTO {
    private Long id;
    private String username;
    private String email;
    private String avatar;
}
