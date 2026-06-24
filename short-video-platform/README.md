# 星潮短视频平台

一个适合课程大作业提交与答辩演示的短视频分享平台，采用前后端分离架构：

- 前端：`Vue 3 + Vite + Pinia + Vue Router + Element Plus`
- 后端：`Spring Boot 3 + MySQL + MyBatis XML`
- 文件存储：后端本地 `upload` 目录

## 默认账号

- 普通用户：`student / 123456`
- 审核员：`reviewer / 123456`
- 管理员：`admin / 123456`

## 核心功能

- 普通用户：注册登录、修改资料、上传视频、浏览推荐流、视频播放、点赞、收藏、评论、关注、查看作品、查看收藏、查看关注
- 审核员：审核中心查看待审核视频、页面内预览视频、通过或驳回、填写审核意见、查看审核记录
- 管理员：数据概览、用户管理、视频管理、分类管理、评论管理、审核记录查看

## 目录结构

```text
short-video-platform
├─ backend
│  ├─ src/main/java/com/example/shortvideo
│  ├─ src/main/resources/mapper
│  └─ upload
├─ frontend
└─ sql
```

## 运行步骤

### 1. 初始化数据库

执行：

```sql
source short_video_platform.sql;
```

SQL 文件路径：

`sql/short_video_platform.sql`

### 2. 启动后端

修改 `backend/src/main/resources/application.yml` 中的 MySQL 账号密码后，在 `backend` 目录执行：

```bash
mvn spring-boot:run
```

后端默认地址：`http://localhost:8080`

### 3. 启动前端

在 `frontend` 目录执行：

```bash
npm install
npm run dev
```

前端默认地址：`http://localhost:5173`

## 上传目录说明

- 头像：`backend/upload/avatar`
- 封面：`backend/upload/cover`
- 视频：`backend/upload/video`

数据库仅保存访问路径，例如：

- `/upload/avatar/xxx.png`
- `/upload/cover/xxx.jpg`
- `/upload/video/xxx.mp4`

## 接口说明

### 认证接口

- `POST /api/auth/login` 登录
- `POST /api/auth/register` 注册
- `GET /api/auth/me` 当前登录用户

### 前台公开接口

- `GET /api/public/videos` 推荐视频分页
- `GET /api/public/videos/{id}` 视频详情
- `GET /api/public/videos/{id}/comments` 视频评论
- `GET /api/public/videos/hot` 热门推荐
- `GET /api/public/categories` 分类列表

### 用户接口

- `PUT /api/user/profile` 修改资料
- `GET /api/user/profile/{userId}` 用户主页
- `POST /api/user/videos` 发布视频
- `GET /api/user/videos/mine` 我的作品
- `GET /api/user/videos/favorites` 我的收藏
- `GET /api/user/follows` 我的关注

### 交互接口

- `POST /api/interactions/play/{videoId}` 播放计数
- `POST /api/interactions/like/{videoId}` 点赞/取消点赞
- `POST /api/interactions/favorite/{videoId}` 收藏/取消收藏
- `POST /api/interactions/follow/{followUserId}` 关注/取消关注
- `POST /api/interactions/comment` 发表评论

### 上传接口

- `POST /api/upload/video` 上传视频
- `POST /api/upload/cover` 上传封面
- `POST /api/upload/avatar` 上传头像

### 审核接口

- `GET /api/review/pending` 待审核视频
- `POST /api/review/audit` 审核视频
- `GET /api/review/records` 审核记录

### 管理接口

- `GET /api/admin/dashboard` 数据概览
- `GET /api/admin/users` 用户分页
- `PUT /api/admin/users/status` 启用/禁用用户
- `GET /api/admin/videos` 视频分页
- `DELETE /api/admin/videos/{videoId}` 删除视频
- `GET /api/admin/categories` 分类列表
- `POST /api/admin/categories` 新增或修改分类
- `DELETE /api/admin/categories/{id}` 删除分类
- `GET /api/admin/comments` 评论分页
- `DELETE /api/admin/comments/{commentId}` 删除评论

## 答辩演示建议流程

1. 使用普通用户登录，上传视频并提交审核
2. 切换审核员登录，在审核中心预览视频并审核通过
3. 回到普通用户或游客首页，查看推荐流并进入详情页播放
4. 演示点赞、收藏、评论、关注
5. 使用管理员登录，展示用户管理、视频管理、分类管理、评论管理和审核记录
