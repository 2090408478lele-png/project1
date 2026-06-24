<template>
  <div class="page-shell video-detail-page two-column">
    <section>
      <div class="glass-panel player-shell">
        <div class="player-head">
          <div>
            <span class="hero-badge">沉浸式播放</span>
            <h1>{{ video.title }}</h1>
          </div>
          <div class="play-metas">
            <span>{{ video.playCount || 0 }} 次播放</span>
            <span>{{ video.commentCount || 0 }} 条评论</span>
          </div>
        </div>
        <VideoPlayer :src="video.videoUrl" :poster="video.coverUrl" @played="onPlayed" />
      </div>

      <div class="glass-panel info-panel">
        <div class="title-line">
          <div>
            <span class="tag">{{ video.categoryName || '未分类' }}</span>
            <p class="description">{{ video.description || '上传者暂未填写简介。' }}</p>
          </div>
          <div class="actions">
            <el-button class="gradient-button" type="primary" @click="handleLike">点赞 {{ video.likeCount || 0 }}</el-button>
            <el-button @click="handleFavorite">收藏 {{ video.favoriteCount || 0 }}</el-button>
          </div>
        </div>
        <div class="author-line">
          <div class="author-box">
            <img :src="video.authorAvatar || defaultAvatar" />
            <div>
              <div class="author-name">{{ video.authorName }}</div>
              <div class="meta-text">{{ video.createdAt?.slice?.(0, 10) || '刚刚发布' }}</div>
            </div>
          </div>
          <el-button @click="handleFollow">关注作者</el-button>
        </div>
      </div>

      <div class="glass-panel comment-panel">
        <div class="surface-header">
          <div>
            <h2 class="section-title">评论互动</h2>
            <div class="section-subtitle">围绕作品内容交流观点，保持页面内闭环互动体验。</div>
          </div>
        </div>
        <div class="comment-input">
          <el-input v-model="commentForm.content" placeholder="说说你对这条内容的看法" />
          <el-button class="gradient-button" type="primary" @click="submitComment">发表评论</el-button>
        </div>
        <div class="comment-list">
          <div v-for="item in comments" :key="item.id" class="comment-item soft-panel">
            <img :src="item.avatar || defaultAvatar" />
            <div class="comment-body">
              <div class="comment-head">
                <span>{{ item.nickname }}</span>
                <span class="meta-text">{{ item.createdAt?.slice?.(0, 16) }}</span>
              </div>
              <div class="comment-content">{{ item.content }}</div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <aside class="side-column">
      <div class="glass-panel side-panel">
        <h2 class="section-title">热门推荐</h2>
        <div class="side-list">
          <router-link v-for="item in hotVideos" :key="item.id" :to="`/video/${item.id}`" class="side-item soft-panel">
            <img :src="item.coverUrl" />
            <div>
              <div class="side-title">{{ item.title }}</div>
              <div class="meta-text">{{ item.playCount }} 播放 · {{ item.likeCount }} 点赞</div>
            </div>
          </router-link>
        </div>
      </div>
    </aside>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref, watch } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import VideoPlayer from '../components/VideoPlayer.vue'
import { getCommentsApi, getHotVideosApi, getVideoDetailApi, addPlayApi } from '../api/video'
import { commentApi, toggleFavoriteApi, toggleFollowApi, toggleLikeApi } from '../api/interaction'

const route = useRoute()
const video = ref({})
const comments = ref([])
const hotVideos = ref([])
const commentForm = reactive({ videoId: null, content: '' })
const defaultAvatar = 'https://dummyimage.com/100x100/1a2438/ffffff&text=U'

const loadDetail = async () => {
  const id = route.params.id
  video.value = await getVideoDetailApi(id)
  comments.value = await getCommentsApi(id)
  hotVideos.value = await getHotVideosApi()
  commentForm.videoId = Number(id)
}

const onPlayed = async () => {
  await addPlayApi(route.params.id)
}

const handleLike = async () => {
  await toggleLikeApi(route.params.id)
  ElMessage.success('操作成功')
  loadDetail()
}

const handleFavorite = async () => {
  await toggleFavoriteApi(route.params.id)
  ElMessage.success('操作成功')
  loadDetail()
}

const handleFollow = async () => {
  await toggleFollowApi(video.value.userId)
  ElMessage.success('操作成功')
}

const submitComment = async () => {
  await commentApi(commentForm)
  commentForm.content = ''
  loadDetail()
}

watch(() => route.params.id, loadDetail)
onMounted(loadDetail)
</script>

<style scoped>
.video-detail-page {
  align-items: start;
}

.player-shell,
.info-panel,
.comment-panel,
.side-panel {
  padding: 24px;
}

.player-head {
  display: flex;
  justify-content: space-between;
  gap: 18px;
  margin-bottom: 18px;
}

.player-head h1 {
  margin: 14px 0 0;
  font-size: 32px;
}

.play-metas {
  display: flex;
  flex-direction: column;
  gap: 10px;
  color: var(--text-3);
  font-size: 13px;
  text-align: right;
}

.info-panel,
.comment-panel {
  margin-top: 20px;
}

.title-line {
  display: flex;
  justify-content: space-between;
  gap: 20px;
}

.description {
  margin: 16px 0 0;
  color: var(--text-2);
  line-height: 1.8;
}

.actions {
  display: flex;
  align-items: flex-start;
  gap: 10px;
}

.author-line {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 24px;
  padding-top: 20px;
  border-top: 1px solid var(--line);
}

.author-box {
  display: flex;
  align-items: center;
  gap: 14px;
}

.author-box img,
.comment-item img {
  width: 48px;
  height: 48px;
  border-radius: 50%;
}

.author-name {
  font-weight: 700;
}

.comment-input {
  display: grid;
  grid-template-columns: 1fr auto;
  gap: 12px;
}

.comment-list {
  display: flex;
  flex-direction: column;
  gap: 14px;
  margin-top: 18px;
}

.comment-item {
  display: flex;
  gap: 12px;
  padding: 16px;
}

.comment-body {
  flex: 1;
}

.comment-head {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  margin-bottom: 8px;
}

.comment-content {
  color: var(--text-2);
  line-height: 1.7;
}

.side-column {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.side-list {
  display: flex;
  flex-direction: column;
  gap: 14px;
  margin-top: 18px;
}

.side-item {
  display: grid;
  grid-template-columns: 118px 1fr;
  gap: 12px;
  padding: 12px;
}

.side-item img {
  width: 118px;
  height: 84px;
  border-radius: 12px;
  object-fit: cover;
}

.side-title {
  line-height: 1.6;
  font-weight: 600;
}

@media (max-width: 900px) {
  .player-head,
  .title-line,
  .author-line,
  .comment-input {
    grid-template-columns: 1fr;
    display: flex;
    flex-direction: column;
  }

  .play-metas {
    text-align: left;
  }
}
</style>
