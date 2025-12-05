package com.example.blog.controller;

import com.example.blog.common.ApiResponse;
import com.example.blog.common.PageResult;
import com.example.blog.dto.ArticleDTO;
import com.example.blog.dto.CreateArticleDTO;
import com.example.blog.service.ArticleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;

/**
 * 文章控制器
 */
@Slf4j
@RestController
@RequestMapping("/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    /**
     * 创建文章
     */
    @PostMapping("/create")
    public ApiResponse<String> createArticle(HttpServletRequest request, @RequestBody CreateArticleDTO createArticleDTO) {
        Long userId = (Long) request.getAttribute("userId");
        return articleService.createArticle(userId, createArticleDTO);
    }

    /**
     * 获取文章列表
     */
    @GetMapping("/list")
    public ApiResponse<PageResult<ArticleDTO>> getArticleList(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) Integer status) {
        return articleService.getArticleList(current, size, status);
    }

    /**
     * 获取文章详情
     */
    @GetMapping("/detail/{id}")
    public ApiResponse<ArticleDTO> getArticleDetail(@PathVariable Long id) {
        return articleService.getArticleById(id);
    }

    /**
     * 获取用户文章列表
     */
    @GetMapping("/user-articles")
    public ApiResponse<PageResult<ArticleDTO>> getUserArticles(
            HttpServletRequest request,
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size) {
        Long userId = (Long) request.getAttribute("userId");
        return articleService.getUserArticles(userId, current, size);
    }

    /**
     * 更新文章
     */
    @PutMapping("/update/{id}")
    public ApiResponse<String> updateArticle(
            HttpServletRequest request,
            @PathVariable Long id,
            @RequestBody CreateArticleDTO createArticleDTO) {
        Long userId = (Long) request.getAttribute("userId");
        return articleService.updateArticle(id, userId, createArticleDTO);
    }

    /**
     * 删除文章
     */
    @DeleteMapping("/delete/{id}")
    public ApiResponse<String> deleteArticle(HttpServletRequest request, @PathVariable Long id) {
        Long userId = (Long) request.getAttribute("userId");
        return articleService.deleteArticle(id, userId);
    }
}
