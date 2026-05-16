-- Database initialization for Speech Social Platform

CREATE DATABASE IF NOT EXISTS speech_platform DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE speech_platform;

SET NAMES utf8mb4;

-- 1. Users Table
CREATE TABLE IF NOT EXISTS `users` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
  `password` VARCHAR(255) NOT NULL COMMENT '加密密码(MD5)',
  `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
  `avatar` VARCHAR(500) DEFAULT 'https://ui-avatars.com/api/?name=User&background=random' COMMENT '头像URL',
  `bio` VARCHAR(255) DEFAULT '这个人很懒，什么都没有写' COMMENT '个人简介',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 2. Articles Table
CREATE TABLE IF NOT EXISTS `articles` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `author_id` BIGINT NOT NULL COMMENT '作者ID',
  `title` VARCHAR(200) NOT NULL COMMENT '标题',
  `category` VARCHAR(50) DEFAULT '其他' COMMENT '文章分类',
  `summary` VARCHAR(500) DEFAULT NULL COMMENT '摘要',
  `content` LONGTEXT NOT NULL COMMENT '内容(HTML/Markdown)',
  `cover_image` VARCHAR(500) DEFAULT NULL COMMENT '封面图',
  `views` INT DEFAULT 0 COMMENT '浏览量',
  `likes` INT DEFAULT 0 COMMENT '点赞数',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (`author_id`) REFERENCES `users`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章表';

-- 3. Comments Table
CREATE TABLE IF NOT EXISTS `comments` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `article_id` BIGINT NOT NULL COMMENT '文章ID',
  `user_id` BIGINT NOT NULL COMMENT '评论用户ID',
  `content` TEXT NOT NULL COMMENT '评论内容',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (`article_id`) REFERENCES `articles`(`id`) ON DELETE CASCADE,
  FOREIGN KEY (`user_id`) REFERENCES `users`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评论表';

-- 4. Mock Data
INSERT INTO `users` (`username`, `password`, `nickname`, `bio`) VALUES 
('admin', 'e10adc3949ba59abbe56e057f20f883e', '管理员', '言说社交平台管理员'),
('demo', 'e10adc3949ba59abbe56e057f20f883e', '演示用户', '热爱生活，热爱写作');

INSERT INTO `articles` (`author_id`, `title`, `summary`, `content`, `cover_image`) VALUES 
(1, '欢迎来到言说', '这是一个基于传统SSM的现代化社交平台。', '<h2>欢迎</h2><p>言说社交平台致力于提供极致的写作与阅读体验...</p>', 'https://images.unsplash.com/photo-1499750310159-5254f4cc1555?auto=format&fit=crop&w=800&q=80'),
(2, '春天的故事', '春天是一个美丽的季节...', '<p>春天来了，万物复苏...</p>', 'https://images.unsplash.com/photo-1490750967868-58cb75069ed6?auto=format&fit=crop&w=800&q=80');

