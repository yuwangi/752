package com.longmao.speech.service;

import com.longmao.speech.entity.Article;
import com.longmao.speech.mapper.ArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    public List<Article> getAllArticles() {
        return articleMapper.findAll();
    }

    public Article getArticleById(Long id) {
        articleMapper.incrementViews(id);
        return articleMapper.findById(id);
    }

    public void likeArticle(Long id) {
        articleMapper.incrementLikes(id);
    }

    public Article publish(Article article) {
        articleMapper.insert(article);
        return article;
    }

    public List<Article> getArticlesByAuthorId(Long authorId) {
        return articleMapper.findByAuthorId(authorId);
    }

    public void deleteArticle(Long id) {
        articleMapper.deleteById(id);
    }

    public void updateArticle(Article article) {
        articleMapper.update(article);
    }
}
