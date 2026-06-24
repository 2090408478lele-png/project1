<template>
  <div class="page-shell upload-page">
    <section class="upload-hero glass-panel">
      <div>
        <span class="hero-badge">Creator Studio</span>
        <h1 class="gradient-text">发布你的下一条高完成度作品</h1>
        <p class="section-subtitle">采用创作工作台式布局，左侧专注内容信息，右侧实时展示素材状态、上传预览与发布建议。</p>
      </div>
      <div class="hero-note soft-panel">
        <div class="note-title">发布流程</div>
        <div class="note-list">
          <span>1. 上传视频与封面</span>
          <span>2. 完善标题、简介、分类与标签</span>
          <span>3. 提交审核，等待审核员处理</span>
        </div>
      </div>
    </section>

    <div class="creator-grid">
      <section class="glass-panel editor-panel">
        <div class="panel-head">
          <div>
            <h2 class="section-title">内容信息</h2>
            <div class="section-subtitle">尽量把标题和标签写得更明确，有助于平台展示和答辩演示。</div>
          </div>
          <div class="status-pill">待发布</div>
        </div>

        <el-form :model="form" label-position="top" class="creator-form">
          <el-form-item>
            <template #label>
              <div class="field-head">
                <span>标题</span>
                <span class="meta-text">{{ form.title.length }}/40</span>
              </div>
            </template>
            <el-input v-model="form.title" maxlength="40" show-word-limit placeholder="输入一句能打动用户的标题" />
          </el-form-item>

          <el-form-item>
            <template #label>
              <div class="field-head">
                <span>简介</span>
                <span class="meta-text">{{ form.description.length }}/200</span>
              </div>
            </template>
            <el-input v-model="form.description" type="textarea" :rows="5" maxlength="200" show-word-limit placeholder="描述视频亮点、拍摄场景或想表达的内容" />
          </el-form-item>

          <div class="field-grid">
            <el-form-item>
              <template #label>
                <div class="field-head">
                  <span>分类</span>
                  <span class="meta-text">建议选择最贴近内容的分类</span>
                </div>
              </template>
              <el-select v-model="form.categoryId" placeholder="请选择分类">
                <el-option v-for="item in categories" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>

            <el-form-item>
              <template #label>
                <div class="field-head">
                  <span>标签</span>
                  <span class="meta-text">示例：校园, 日常, Vlog</span>
                </div>
              </template>
              <el-input v-model="form.tags" placeholder="多个标签用逗号分隔" />
            </el-form-item>
          </div>

          <div class="submit-row">
            <el-button class="gradient-button submit-btn" :loading="submitting" type="primary" @click="submit">提交审核</el-button>
            <div class="meta-text">提交后作品会进入待审核状态，审核通过后会显示在推荐流中。</div>
          </div>
        </el-form>
      </section>

      <aside class="side-stack">
        <section class="glass-panel asset-panel">
          <div class="panel-head compact">
            <div>
              <h2 class="section-title">上传素材</h2>
              <div class="section-subtitle">支持视频与封面分开上传，并即时查看状态。</div>
            </div>
          </div>

          <div class="upload-stack">
            <el-upload class="upload-box" drag :auto-upload="false" :show-file-list="false" :on-change="uploadVideo">
              <div class="upload-content">
                <strong>上传视频文件</strong>
                <span>支持 MP4 / WebM / OGG，推荐竖屏比例</span>
                <span class="meta-text">{{ videoState.name || '拖拽文件到这里，或点击选择本地视频' }}</span>
              </div>
            </el-upload>

            <div v-if="videoState.url" class="preview-card soft-panel">
              <div class="preview-head">
                <span>视频预览</span>
                <span class="meta-text">{{ videoState.sizeText }}</span>
              </div>
              <video :src="videoState.url" controls class="preview-video" />
            </div>

            <el-upload class="upload-box" drag :auto-upload="false" :show-file-list="false" :on-change="uploadCover">
              <div class="upload-content">
                <strong>上传封面图</strong>
                <span>建议使用高清竖版封面，突出主体内容</span>
                <span class="meta-text">{{ coverState.name || '拖拽图片到这里，或点击选择封面图' }}</span>
              </div>
            </el-upload>

            <div v-if="coverState.url" class="cover-preview soft-panel">
              <div class="preview-head">
                <span>封面预览</span>
                <span class="meta-text">{{ coverState.sizeText }}</span>
              </div>
              <img :src="coverState.url" class="cover-image" />
            </div>
          </div>
        </section>

        <section class="glass-panel guide-panel">
          <h3>发布建议</h3>
          <ul>
            <li>标题尽量突出场景与内容亮点，便于答辩时展示完整业务流程。</li>
            <li>封面建议保留主体人物或核心画面，提升列表点击率。</li>
            <li>标签保持 3 到 5 个即可，兼顾检索和视觉整洁度。</li>
          </ul>
        </section>
      </aside>
    </div>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { getCategoriesApi, publishVideoApi } from '../api/video'
import { uploadCoverApi, uploadVideoApi } from '../api/upload'

const categories = ref([])
const submitting = ref(false)
const form = reactive({
  title: '',
  description: '',
  categoryId: '',
  tags: '',
  videoUrl: '',
  coverUrl: ''
})
const videoState = reactive({ name: '', sizeText: '', url: '' })
const coverState = reactive({ name: '', sizeText: '', url: '' })

const formatSize = (size = 0) => {
  if (size > 1024 * 1024) return `${(size / 1024 / 1024).toFixed(2)} MB`
  return `${(size / 1024).toFixed(1)} KB`
}

const uploadVideo = async (file) => {
  videoState.name = file.name
  videoState.sizeText = formatSize(file.size)
  videoState.url = URL.createObjectURL(file.raw)
  const res = await uploadVideoApi(file.raw)
  form.videoUrl = res.url
  ElMessage.success('视频上传成功')
}

const uploadCover = async (file) => {
  coverState.name = file.name
  coverState.sizeText = formatSize(file.size)
  coverState.url = URL.createObjectURL(file.raw)
  const res = await uploadCoverApi(file.raw)
  form.coverUrl = res.url
  ElMessage.success('封面上传成功')
}

const submit = async () => {
  submitting.value = true
  try {
    await publishVideoApi(form)
    ElMessage.success('作品已提交审核')
  } finally {
    submitting.value = false
  }
}

onMounted(async () => {
  categories.value = await getCategoriesApi()
})
</script>

<style scoped>
.upload-page {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.upload-hero {
  padding: 28px;
  display: grid;
  grid-template-columns: minmax(0, 1.5fr) 340px;
  gap: 24px;
}

.upload-hero h1 {
  margin: 14px 0;
  font-size: 42px;
}

.hero-note {
  padding: 20px;
}

.note-title {
  font-size: 18px;
  font-weight: 700;
}

.note-list {
  margin-top: 14px;
  display: flex;
  flex-direction: column;
  gap: 12px;
  color: var(--text-2);
}

.creator-grid {
  display: grid;
  grid-template-columns: minmax(0, 1.4fr) 430px;
  gap: 24px;
}

.editor-panel,
.asset-panel,
.guide-panel {
  padding: 26px;
}

.panel-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
  margin-bottom: 24px;
}

.panel-head.compact {
  margin-bottom: 18px;
}

.status-pill {
  padding: 8px 14px;
  border-radius: 999px;
  background: rgba(255, 182, 87, 0.14);
  color: #ffd18f;
  border: 1px solid rgba(255, 182, 87, 0.22);
  font-size: 12px;
}

.creator-form {
  position: relative;
  z-index: 1;
}

.field-head {
  width: 100%;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.field-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 18px;
}

.submit-row {
  display: flex;
  flex-direction: column;
  gap: 14px;
  margin-top: 10px;
}

.submit-btn {
  width: 220px;
  height: 48px;
  font-size: 15px;
}

.side-stack {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.upload-stack {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.upload-box {
  width: 100%;
}

:deep(.upload-box .el-upload),
:deep(.upload-box .el-upload-dragger) {
  width: 100%;
  border-radius: 22px;
  background: rgba(255, 255, 255, 0.04);
  border: 1px dashed rgba(120, 174, 255, 0.3);
}

.upload-content {
  min-height: 150px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  gap: 10px;
  padding: 18px;
}

.upload-content strong {
  font-size: 18px;
}

.upload-content span {
  color: var(--text-2);
}

.preview-card,
.cover-preview {
  padding: 14px;
}

.preview-head {
  display: flex;
  justify-content: space-between;
  margin-bottom: 12px;
}

.preview-video {
  width: 100%;
  border-radius: 16px;
  background: #000;
}

.cover-preview img {
  width: 100%;
  aspect-ratio: 9 / 14;
  border-radius: 18px;
}

.guide-panel h3 {
  margin: 0 0 14px;
  font-size: 20px;
}

.guide-panel ul {
  margin: 0;
  padding-left: 18px;
  color: var(--text-2);
  line-height: 1.9;
}

@media (max-width: 1180px) {
  .creator-grid,
  .upload-hero {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .upload-hero h1 {
    font-size: 32px;
  }

  .field-grid {
    grid-template-columns: 1fr;
  }

  .submit-btn {
    width: 100%;
  }
}
</style>
