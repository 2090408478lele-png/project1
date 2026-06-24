CREATE DATABASE IF NOT EXISTS short_video_platform DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE short_video_platform;

DROP TABLE IF EXISTS audit_record;
DROP TABLE IF EXISTS user_follow;
DROP TABLE IF EXISTS user_favorite;
DROP TABLE IF EXISTS video_like;
DROP TABLE IF EXISTS video_comment;
DROP TABLE IF EXISTS video;
DROP TABLE IF EXISTS video_category;
DROP TABLE IF EXISTS sys_user_role;
DROP TABLE IF EXISTS sys_role;
DROP TABLE IF EXISTS sys_user;

CREATE TABLE sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(128) NOT NULL,
    nickname VARCHAR(50) NOT NULL,
    avatar VARCHAR(255) DEFAULT NULL,
    signature VARCHAR(255) DEFAULT NULL,
    status TINYINT NOT NULL DEFAULT 1,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL
);

CREATE TABLE sys_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_code VARCHAR(30) NOT NULL UNIQUE,
    role_name VARCHAR(50) NOT NULL
);

CREATE TABLE sys_user_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    UNIQUE KEY uk_user_role (user_id, role_id)
);

CREATE TABLE video_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    sort INT NOT NULL DEFAULT 0,
    status TINYINT NOT NULL DEFAULT 1,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL
);

CREATE TABLE video (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    description VARCHAR(500) DEFAULT NULL,
    category_id BIGINT NOT NULL,
    tags VARCHAR(255) DEFAULT NULL,
    video_url VARCHAR(255) NOT NULL,
    cover_url VARCHAR(255) NOT NULL,
    user_id BIGINT NOT NULL,
    audit_status TINYINT NOT NULL DEFAULT 0 COMMENT '0待审核 1通过 2驳回',
    audit_remark VARCHAR(255) DEFAULT NULL,
    play_count BIGINT NOT NULL DEFAULT 0,
    like_count BIGINT NOT NULL DEFAULT 0,
    favorite_count BIGINT NOT NULL DEFAULT 0,
    comment_count BIGINT NOT NULL DEFAULT 0,
    deleted TINYINT NOT NULL DEFAULT 0,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL
);

CREATE TABLE video_comment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    video_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    content VARCHAR(300) NOT NULL,
    deleted TINYINT NOT NULL DEFAULT 0,
    created_at DATETIME NOT NULL
);

CREATE TABLE video_like (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    video_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL,
    UNIQUE KEY uk_video_like (video_id, user_id)
);

CREATE TABLE user_favorite (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    video_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL,
    UNIQUE KEY uk_user_favorite (video_id, user_id)
);

CREATE TABLE user_follow (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    follow_user_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL,
    UNIQUE KEY uk_user_follow (user_id, follow_user_id)
);

CREATE TABLE audit_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    video_id BIGINT NOT NULL,
    reviewer_id BIGINT NOT NULL,
    audit_status TINYINT NOT NULL,
    audit_remark VARCHAR(255) DEFAULT NULL,
    created_at DATETIME NOT NULL
);

INSERT INTO sys_role (id, role_code, role_name) VALUES
(1, 'USER', '普通用户'),
(2, 'REVIEWER', '审核员'),
(3, 'ADMIN', '管理员');

INSERT INTO sys_user (id, username, password, nickname, avatar, signature, status, created_at, updated_at) VALUES
(1, 'student', '8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92', '校园创作者', NULL, '热爱记录校园生活', 1, NOW(), NOW()),
(2, 'reviewer', '8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92', '平台审核员', NULL, '负责内容审核流转', 1, NOW(), NOW()),
(3, 'admin', '8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92', '系统管理员', NULL, '负责平台运营管理', 1, NOW(), NOW());

INSERT INTO sys_user_role (user_id, role_id) VALUES
(1, 1),
(2, 2),
(3, 3);

INSERT INTO video_category (id, name, sort, status, created_at, updated_at) VALUES
(1, '校园日常', 1, 1, NOW(), NOW()),
(2, '学习分享', 2, 1, NOW(), NOW()),
(3, '运动健身', 3, 1, NOW(), NOW()),
(4, '旅行记录', 4, 1, NOW(), NOW()),
(5, '创意剪辑', 5, 1, NOW(), NOW());
