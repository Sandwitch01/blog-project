package com.example.blog.controller;

import com.example.blog.common.ApiResponse;
import com.example.blog.dto.CommentDTO;
import com.example.blog.service.CommentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 评论控制器
 */
@Slf4j
@RestController
@RequestMapping("/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * 添加评论
     */
    @PostMapping("/add")
    public ApiResponse<String> addComment(
            HttpServletRequest request,
            @RequestBody Map<String, Object> params) {
        Long userId = (Long) request.getAttribute("userId");
        Long articleId = Long.parseLong(params.get("articleId").toString());
        String content = params.get("content").toString();
        Long parentId = params.get("parentId") != null ? Long.parseLong(params.get("parentId").toString()) : null;

        return commentService.addComment(articleId, userId, content, parentId);
    }

    /**
     * 获取文章的评论列表
     */
    @GetMapping("/list/{articleId}")
    public ApiResponse<List<CommentDTO>> getComments(@PathVariable Long articleId) {
        return commentService.getCommentsByArticle(articleId);
    }

    /**
     * 删除评论
     */
    @DeleteMapping("/delete/{id}")
    public ApiResponse<String> deleteComment(HttpServletRequest request, @PathVariable Long id) {
        Long userId = (Long) request.getAttribute("userId");
        return commentService.deleteComment(id, userId);
    }
}
