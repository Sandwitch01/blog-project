package com.example.blog.service;

import com.example.blog.common.ApiResponse;
import com.example.blog.dto.LoginDTO;
import com.example.blog.dto.RegisterDTO;
import com.example.blog.dto.UserInfoDTO;
import com.example.blog.model.User;
import com.example.blog.mapper.UserMapper;
import com.example.blog.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 用户服务
 */
@Slf4j
@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private JwtUtils jwtUtils;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * 用户注册
     */
    public ApiResponse<String> register(RegisterDTO registerDTO) {
        // 检查用户名是否存在
        User existingUser = userMapper.selectByUsername(registerDTO.getUsername());
        if (existingUser != null) {
            return ApiResponse.error("用户名已存在");
        }

        // 检查邮箱是否存在
        User existingEmail = userMapper.selectByEmail(registerDTO.getEmail());
        if (existingEmail != null) {
            return ApiResponse.error("邮箱已被注册");
        }

        // 创建新用户
        User user = User.builder()
                .username(registerDTO.getUsername())
                .password(passwordEncoder.encode(registerDTO.getPassword()))
                .email(registerDTO.getEmail())
                .status(1)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        userMapper.insert(user);
        return ApiResponse.success("注册成功");
    }

    /**
     * 用户登录
     */
    public ApiResponse<Map<String, Object>> login(LoginDTO loginDTO) {
        User user = userMapper.selectByUsername(loginDTO.getUsername());
        if (user == null) {
            return ApiResponse.error("用户不存在");
        }

        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            return ApiResponse.error("密码错误");
        }

        // 生成Token
        String token = jwtUtils.generateToken(user.getId(), user.getUsername());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", convertToUserInfoDTO(user));

        return ApiResponse.success("登录成功", data);
    }

    /**
     * 获取用户信息
     */
    public ApiResponse<UserInfoDTO> getUserInfo(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            return ApiResponse.error("用户不存在");
        }
        return ApiResponse.success(convertToUserInfoDTO(user));
    }

    /**
     * 更新用户信息
     */
    public ApiResponse<String> updateUserInfo(Long userId, UserInfoDTO userInfoDTO) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            return ApiResponse.error("用户不存在");
        }

        if (userInfoDTO.getEmail() != null) {
            user.setEmail(userInfoDTO.getEmail());
        }
        if (userInfoDTO.getAvatar() != null) {
            user.setAvatar(userInfoDTO.getAvatar());
        }
        user.setUpdatedAt(LocalDateTime.now());

        userMapper.updateById(user);
        return ApiResponse.success("更新成功");
    }

    /**
     * 转换为UserInfoDTO
     */
    private UserInfoDTO convertToUserInfoDTO(User user) {
        UserInfoDTO dto = new UserInfoDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setAvatar(user.getAvatar());
        return dto;
    }
}
