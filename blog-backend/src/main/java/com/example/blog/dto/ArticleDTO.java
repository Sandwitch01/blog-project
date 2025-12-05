package com.example.blog.dto;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 文章DTO
 */
@Data
public class ArticleDTO {
    private Long id;
    private String title;
    private String content;
    private String summary;
    private String coverImage;
    private Long userId;
    private String username;
    private Integer viewCount;
    private Integer commentCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer status;
    private Integer isPublic;
}
