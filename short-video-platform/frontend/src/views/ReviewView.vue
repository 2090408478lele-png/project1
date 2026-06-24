<template>
  <div class="page-shell review-page">
    <section class="glass-panel review-hero">
      <div>
        <span class="hero-badge">Review Workspace</span>
        <h1 class="gradient-text">在同一页面完成视频预览与审核决策</h1>
        <p class="section-subtitle">审核员不需要下载视频，直接在当前界面播放、填写意见并提交审核结果。</p>
      </div>
      <div class="hero-mini-stats soft-panel">
        <strong>{{ page.total }}</strong>
        <span>当前待审核内容</span>
      </div>
    </section>

    <section class="glass-panel review-panel">
      <div class="header-line">
        <div>
          <h2 class="section-title">待审核视频</h2>
          <div class="section-subtitle">支持通过、驳回与填写审核意见，页面内完成完整审核流。</div>
        </div>
        <el-pagination
          background
          layout="prev, pager, next"
          :total="page.total"
          :page-size="query.pageSize"
          v-model:current-page="query.pageNum"
          @current-change="loadData"
        />
      </div>

      <div class="review-list">
        <div v-for="item in page.records" :key="item.id" class="review-item soft-panel">
          <div class="player-wrap">
            <video :src="item.videoUrl" :poster="item.coverUrl" controls class="review-video" />
          </div>
          <div class="review-info">
            <div class="meta-row">
              <span class="tag">{{ item.categoryName || '未分类' }}</span>
              <span class="meta-text">作者：{{ item.authorName }}</span>
            </div>
            <h3>{{ item.title }}</h3>
            <p>{{ item.description || '作者未填写简介。' }}</p>
            <el-input v-model="auditForms[item.id]" placeholder="驳回时填写审核意见" />
            <div class="btn-row">
              <el-button type="success" @click="submitAudit(item.id, 1)">审核通过</el-button>
              <el-button type="danger" @click="submitAudit(item.id, 2)">驳回视频</el-button>
            </div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { auditVideoApi, pendingVideosApi } from '../api/admin'

const page = ref({ total: 0, records: [] })
const query = reactive({ pageNum: 1, pageSize: 10 })
const auditForms = reactive({})

const loadData = async () => {
  page.value = await pendingVideosApi(query)
}

const submitAudit = async (videoId, auditStatus) => {
  await auditVideoApi({
    videoId,
    auditStatus,
    auditRemark: auditForms[videoId] || ''
  })
  ElMessage.success('审核完成')
  loadData()
}

onMounted(loadData)
</script>

<style scoped>
.review-page {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.review-hero,
.review-panel {
  padding: 26px;
}

.review-hero {
  display: flex;
  align-items: end;
  justify-content: space-between;
  gap: 24px;
}

.review-hero h1 {
  margin: 14px 0;
  font-size: 38px;
}

.hero-mini-stats {
  min-width: 220px;
  padding: 20px;
}

.hero-mini-stats strong {
  display: block;
  font-size: 32px;
}

.hero-mini-stats span {
  color: var(--text-3);
}

.header-line {
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  gap: 18px;
  margin-bottom: 22px;
}

.review-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.review-item {
  display: grid;
  grid-template-columns: 360px 1fr;
  gap: 20px;
  padding: 18px;
}

.review-video {
  width: 100%;
  border-radius: 18px;
  background: #000;
}

.meta-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
}

.review-info h3 {
  margin: 14px 0 10px;
  font-size: 24px;
}

.review-info p {
  color: var(--text-3);
  line-height: 1.8;
}

.btn-row {
  margin-top: 16px;
  display: flex;
  gap: 12px;
}

@media (max-width: 1080px) {
  .review-item,
  .review-hero,
  .header-line {
    grid-template-columns: 1fr;
    display: flex;
    flex-direction: column;
    align-items: stretch;
  }
}
</style>
