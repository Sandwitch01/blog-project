package com.example.blog.dto;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 评论DTO
 */
@Data
public class CommentDTO {
    private Long id;
    private String content;
    private Long articleId;
    private Long userId;
    private String username;
    private String userAvatar;
    private Long parentId;
    private LocalDateTime createdAt;
    private Integer status;
}
