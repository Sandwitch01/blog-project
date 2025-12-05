package com.example.blog.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.blog.common.ApiResponse;
import com.example.blog.common.PageResult;
import com.example.blog.dto.ArticleDTO;
import com.example.blog.dto.CreateArticleDTO;
import com.example.blog.model.Article;
import com.example.blog.model.User;
import com.example.blog.mapper.ArticleMapper;
import com.example.blog.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 文章服务
 */
@Slf4j
@Service
public class ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private UserMapper userMapper;

    /**
     * 创建文章
     */
    public ApiResponse<String> createArticle(Long userId, CreateArticleDTO createArticleDTO) {
        Article article = Article.builder()
                .title(createArticleDTO.getTitle())
                .content(createArticleDTO.getContent())
                .summary(createArticleDTO.getSummary())
                .coverImage(createArticleDTO.getCoverImage())
                .userId(userId)
                .status(createArticleDTO.getStatus() != null ? createArticleDTO.getStatus() : 0)
                .isPublic(createArticleDTO.getIsPublic() != null ? createArticleDTO.getIsPublic() : 1)
                .viewCount(0)
                .commentCount(0)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        articleMapper.insert(article);
        return ApiResponse.success("文章创建成功");
    }

    /**
     * 获取文章详情
     */
    public ApiResponse<ArticleDTO> getArticleById(Long articleId) {
        Article article = articleMapper.selectById(articleId);
        if (article == null) {
            return ApiResponse.error("文章不存在");
        }

        // 增加浏览次数
        article.setViewCount(article.getViewCount() + 1);
        articleMapper.updateById(article);

        return ApiResponse.success(convertToArticleDTO(article));
    }

    /**
     * 获取文章列表（分页）
     */
    public ApiResponse<PageResult<ArticleDTO>> getArticleList(Long current, Long size, Integer status) {
        Page<Article> page = new Page<>(current, size);
        QueryWrapper<Article> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("is_public", 1);
        if (status != null) {
            queryWrapper.eq("status", status);
        } else {
            queryWrapper.eq("status", 1);
        }
        queryWrapper.orderByDesc("created_at");

        Page<Article> result = articleMapper.selectPage(page, queryWrapper);

        List<ArticleDTO> records = result.getRecords().stream()
                .map(this::convertToArticleDTO)
                .collect(Collectors.toList());

        PageResult<ArticleDTO> pageResult = new PageResult<>(
                records,
                result.getTotal(),
                result.getPages(),
                result.getCurrent(),
                result.getSize()
        );

        return ApiResponse.success(pageResult);
    }

    /**
     * 获取用户文章列表
     */
    public ApiResponse<PageResult<ArticleDTO>> getUserArticles(Long userId, Long current, Long size) {
        Page<Article> page = new Page<>(current, size);
        QueryWrapper<Article> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.orderByDesc("created_at");

        Page<Article> result = articleMapper.selectPage(page, queryWrapper);

        List<ArticleDTO> records = result.getRecords().stream()
                .map(this::convertToArticleDTO)
                .collect(Collectors.toList());

        PageResult<ArticleDTO> pageResult = new PageResult<>(
                records,
                result.getTotal(),
                result.getPages(),
                result.getCurrent(),
                result.getSize()
        );

        return ApiResponse.success(pageResult);
    }

    /**
     * 更新文章
     */
    public ApiResponse<String> updateArticle(Long articleId, Long userId, CreateArticleDTO createArticleDTO) {
        Article article = articleMapper.selectById(articleId);
        if (article == null) {
            return ApiResponse.error("文章不存在");
        }

        if (!article.getUserId().equals(userId)) {
            return ApiResponse.error("没有权限修改");
        }

        article.setTitle(createArticleDTO.getTitle());
        article.setContent(createArticleDTO.getContent());
        article.setSummary(createArticleDTO.getSummary());
        article.setCoverImage(createArticleDTO.getCoverImage());
        article.setStatus(createArticleDTO.getStatus());
        article.setIsPublic(createArticleDTO.getIsPublic());
        article.setUpdatedAt(LocalDateTime.now());

        articleMapper.updateById(article);
        return ApiResponse.success("文章更新成功");
    }

    /**
     * 删除文章
     */
    public ApiResponse<String> deleteArticle(Long articleId, Long userId) {
        Article article = articleMapper.selectById(articleId);
        if (article == null) {
            return ApiResponse.error("文章不存在");
        }

        if (!article.getUserId().equals(userId)) {
            return ApiResponse.error("没有权限删除");
        }

        articleMapper.deleteById(articleId);
        return ApiResponse.success("文章删除成功");
    }

    /**
     * 转换为ArticleDTO
     */
    private ArticleDTO convertToArticleDTO(Article article) {
        User user = userMapper.selectById(article.getUserId());
        ArticleDTO dto = new ArticleDTO();
        dto.setId(article.getId());
        dto.setTitle(article.getTitle());
        dto.setContent(article.getContent());
        dto.setSummary(article.getSummary());
        dto.setCoverImage(article.getCoverImage());
        dto.setUserId(article.getUserId());
        dto.setUsername(user != null ? user.getUsername() : "Unknown");
        dto.setViewCount(article.getViewCount());
        dto.setCommentCount(article.getCommentCount());
        dto.setCreatedAt(article.getCreatedAt());
        dto.setUpdatedAt(article.getUpdatedAt());
        dto.setStatus(article.getStatus());
        dto.setIsPublic(article.getIsPublic());
        return dto;
    }
}
