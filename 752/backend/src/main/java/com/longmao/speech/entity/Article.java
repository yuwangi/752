package com.longmao.speech.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Article {
    private Long id;
    private Long authorId;
    private String title;
    private String category;
    private String summary;
    private String content;
    private String coverImage;
    private Integer views;
    private Integer likes;
    private Date createdAt;
    private Date updatedAt;

    // Transient fields for View
    private String authorName;
    private String authorAvatar;
}
