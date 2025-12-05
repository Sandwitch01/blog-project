package com.example.blog.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.blog.common.ApiResponse;
import com.example.blog.dto.CommentDTO;
import com.example.blog.model.Article;
import com.example.blog.model.Comment;
import com.example.blog.model.User;
import com.example.blog.mapper.ArticleMapper;
import com.example.blog.mapper.CommentMapper;
import com.example.blog.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 评论服务
 */
@Slf4j
@Service
public class CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private UserMapper userMapper;

    /**
     * 添加评论
     */
    public ApiResponse<String> addComment(Long articleId, Long userId, String content, Long parentId) {
        // 检查文章是否存在
        Article article = articleMapper.selectById(articleId);
        if (article == null) {
            return ApiResponse.error("文章不存在");
        }

        Comment comment = Comment.builder()
                .content(content)
                .articleId(articleId)
                .userId(userId)
                .parentId(parentId)
                .status(1)
                .createdAt(LocalDateTime.now())
                .build();

        commentMapper.insert(comment);

        // 更新文章评论数
        article.setCommentCount(article.getCommentCount() + 1);
        articleMapper.updateById(article);

        return ApiResponse.success("评论成功");
    }

    /**
     * 获取文章评论列表
     */
    public ApiResponse<List<CommentDTO>> getCommentsByArticle(Long articleId) {
        QueryWrapper<Comment> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("article_id", articleId);
        queryWrapper.eq("status", 1);
        queryWrapper.orderByDesc("created_at");

        List<Comment> comments = commentMapper.selectList(queryWrapper);
        List<CommentDTO> commentDTOs = comments.stream()
                .map(this::convertToCommentDTO)
                .collect(Collectors.toList());

        return ApiResponse.success(commentDTOs);
    }

    /**
     * 删除评论
     */
    public ApiResponse<String> deleteComment(Long commentId, Long userId) {
        Comment comment = commentMapper.selectById(commentId);
        if (comment == null) {
            return ApiResponse.error("评论不存在");
        }

        if (!comment.getUserId().equals(userId)) {
            return ApiResponse.error("没有权限删除");
        }

        commentMapper.deleteById(commentId);

        // 更新文章评论数
        Article article = articleMapper.selectById(comment.getArticleId());
        if (article != null) {
            article.setCommentCount(Math.max(0, article.getCommentCount() - 1));
            articleMapper.updateById(article);
        }

        return ApiResponse.success("评论删除成功");
    }

    /**
     * 转换为CommentDTO
     */
    private CommentDTO convertToCommentDTO(Comment comment) {
        User user = userMapper.selectById(comment.getUserId());
        CommentDTO dto = new CommentDTO();
        dto.setId(comment.getId());
        dto.setContent(comment.getContent());
        dto.setArticleId(comment.getArticleId());
        dto.setUserId(comment.getUserId());
        dto.setUsername(user != null ? user.getUsername() : "Unknown");
        dto.setUserAvatar(user != null ? user.getAvatar() : null);
        dto.setParentId(comment.getParentId());
        dto.setCreatedAt(comment.getCreatedAt());
        dto.setStatus(comment.getStatus());
        return dto;
    }
}
