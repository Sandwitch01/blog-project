package com.example.blog.dto;

import lombok.Data;
import java.util.List;

/**
 * 创建/更新文章DTO
 */
@Data
public class CreateArticleDTO {
    private String title;
    private String content;
    private String summary;
    private String coverImage;
    private Integer status;
    private Integer isPublic;
    private List<Long> categoryIds;
    private List<Long> tagIds;
}
