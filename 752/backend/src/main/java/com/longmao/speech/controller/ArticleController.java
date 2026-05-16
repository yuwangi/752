package com.longmao.speech.controller;

import com.longmao.speech.common.Result;
import com.longmao.speech.entity.Article;
import com.longmao.speech.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @GetMapping
    public Result<List<Article>> list() {
        return Result.success(articleService.getAllArticles());
    }

    @GetMapping("/{id}")
    public Result<Article> detail(@PathVariable Long id) {
        return Result.success(articleService.getArticleById(id));
    }

    @PostMapping("/{id}/like")
    public Result<String> like(@PathVariable Long id) {
        articleService.likeArticle(id);
        return Result.success("Liked successfully");
    }

    @PostMapping
    public Result<Article> publish(@RequestBody Article article) {
        return Result.success(articleService.publish(article));
    }

    @GetMapping("/user/{userId}")
    public Result<List<Article>> listByUser(@PathVariable Long userId) {
        return Result.success(articleService.getArticlesByAuthorId(userId));
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        articleService.deleteArticle(id);
        return Result.success("Deleted successfully");
    }

    @PutMapping
    public Result<String> update(@RequestBody Article article) {
        articleService.updateArticle(article);
        return Result.success("Updated successfully");
    }
}
