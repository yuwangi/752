package com.longmao.speech.service;

import com.longmao.speech.entity.Comment;
import com.longmao.speech.mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    @Autowired
    private CommentMapper commentMapper;

    public List<Comment> getCommentsByArticleId(Long articleId) {
        return commentMapper.findByArticleId(articleId);
    }

    public Comment addComment(Comment comment) {
        commentMapper.insert(comment);
        return comment;
    }
}
