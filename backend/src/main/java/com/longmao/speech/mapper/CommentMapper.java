package com.longmao.speech.mapper;

import com.longmao.speech.entity.Comment;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CommentMapper {

    @Select("SELECT c.*, u.nickname as userName, u.avatar as userAvatar " +
            "FROM comments c " +
            "LEFT JOIN users u ON c.user_id = u.id " +
            "WHERE c.article_id = #{articleId} " +
            "ORDER BY c.created_at ASC")
    List<Comment> findByArticleId(@Param("articleId") Long articleId);

    @Insert("INSERT INTO comments(article_id, user_id, content) " +
            "VALUES(#{articleId}, #{userId}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Comment comment);
}
