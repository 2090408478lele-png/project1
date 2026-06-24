<template>
  <router-link :to="`/video/${video.id}`" class="card glass-panel">
    <div class="thumb">
      <img :src="video.coverUrl" class="cover-image" />
      <div class="thumb-overlay"></div>
      <div class="stats-chip">{{ formatCount(video.playCount) }} 播放</div>
      <div class="quick-metas">
        <span>{{ video.categoryName || '未分类' }}</span>
        <span>{{ formatCount(video.likeCount) }} 点赞</span>
      </div>
    </div>
    <div class="content">
      <div class="tag-row">
        <span class="tag">{{ video.categoryName || '未分类' }}</span>
      </div>
      <h3>{{ video.title }}</h3>
      <p>{{ video.description || '上传者暂未填写简介' }}</p>
      <div class="footer">
        <div class="author">
          <img :src="video.authorAvatar || defaultAvatar" />
          <div>
            <div class="author-name">{{ video.authorName }}</div>
            <div class="meta-text">{{ formatDate(video.createdAt) }}</div>
          </div>
        </div>
        <span class="meta-text">收藏 {{ formatCount(video.favoriteCount) }}</span>
      </div>
    </div>
  </router-link>
</template>

<script setup>
defineProps({
  video: Object
})

const defaultAvatar = 'https://dummyimage.com/100x100/1a2438/ffffff&text=U'

const formatCount = (value = 0) => {
  if (value >= 10000) return `${(value / 10000).toFixed(1)}w`
  return value
}

const formatDate = (value) => {
  if (!value) return '刚刚发布'
  return String(value).slice(0, 10)
}
</script>

<style scoped>
.card {
  display: block;
  overflow: hidden;
  transition: transform 0.25s ease, box-shadow 0.25s ease, border-color 0.25s ease;
}

.card:hover {
  transform: translateY(-8px) scale(1.01);
  border-color: rgba(111, 191, 255, 0.22);
  box-shadow: 0 30px 60px rgba(0, 0, 0, 0.28);
}

.thumb {
  position: relative;
  aspect-ratio: 9 / 14;
  overflow: hidden;
}

.thumb img {
  transition: transform 0.35s ease;
}

.card:hover .thumb img {
  transform: scale(1.06);
}

.thumb-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, transparent 35%, rgba(4, 8, 18, 0.78) 100%);
}

.stats-chip {
  position: absolute;
  left: 16px;
  top: 16px;
  padding: 8px 12px;
  border-radius: 999px;
  font-size: 12px;
  background: rgba(5, 10, 20, 0.55);
  border: 1px solid rgba(255, 255, 255, 0.12);
}

.quick-metas {
  position: absolute;
  left: 16px;
  right: 16px;
  bottom: 16px;
  display: flex;
  justify-content: space-between;
  color: rgba(255, 255, 255, 0.9);
  font-size: 12px;
}

.content {
  padding: 18px;
}

h3 {
  margin: 12px 0 10px;
  font-size: 18px;
  line-height: 1.5;
}

p {
  margin: 0;
  color: var(--text-3);
  line-height: 1.7;
  min-height: 48px;
}

.footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
  margin-top: 18px;
}

.author {
  display: flex;
  align-items: center;
  gap: 10px;
  min-width: 0;
}

.author img {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  object-fit: cover;
}

.author-name {
  font-size: 14px;
  font-weight: 600;
}
</style>
