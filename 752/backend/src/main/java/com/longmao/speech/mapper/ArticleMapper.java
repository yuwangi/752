package com.longmao.speech.mapper;

import com.longmao.speech.entity.Article;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ArticleMapper {

    @Select("SELECT a.*, a.author_id as authorId, u.nickname as authorName, u.avatar as authorAvatar " +
            "FROM articles a " +
            "LEFT JOIN users u ON a.author_id = u.id " +
            "ORDER BY a.created_at DESC")
    List<Article> findAll();

    @Select("SELECT a.*, a.author_id as authorId, u.nickname as authorName, u.avatar as authorAvatar " +
            "FROM articles a " +
            "LEFT JOIN users u ON a.author_id = u.id " +
            "WHERE a.id = #{id}")
    Article findById(@Param("id") Long id);

    @Insert("INSERT INTO articles(author_id, title, category, summary, content, cover_image) " +
            "VALUES(#{authorId}, #{title}, #{category}, #{summary}, #{content}, #{coverImage})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Article article);
    
    @Update("UPDATE articles SET views = views + 1 WHERE id = #{id}")
    void incrementViews(@Param("id") Long id);

    @Update("UPDATE articles SET likes = likes + 1 WHERE id = #{id}")
    void incrementLikes(@Param("id") Long id);

    @Select("SELECT a.*, u.nickname as authorName, u.avatar as authorAvatar " +
            "FROM articles a " +
            "LEFT JOIN users u ON a.author_id = u.id " +
            "WHERE a.author_id = #{authorId} " +
            "ORDER BY a.created_at DESC")
    List<Article> findByAuthorId(@Param("authorId") Long authorId);

    @Delete("DELETE FROM articles WHERE id = #{id}")
    void deleteById(@Param("id") Long id);

    @Update("UPDATE articles SET title = #{title}, category = #{category}, content = #{content}, summary = #{summary}, cover_image = #{coverImage} WHERE id = #{id}")
    void update(Article article);
}
