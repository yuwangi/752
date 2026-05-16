package com.longmao.speech.controller;

import com.longmao.speech.common.Result;
import com.longmao.speech.entity.Comment;
import com.longmao.speech.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @GetMapping("/article/{articleId}")
    public Result<List<Comment>> getByArticleId(@PathVariable Long articleId) {
        return Result.success(commentService.getCommentsByArticleId(articleId));
    }

    @PostMapping
    public Result<Comment> addComment(@RequestBody Comment comment) {
        return Result.success(commentService.addComment(comment));
    }
}
