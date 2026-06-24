<template>
  <div class="page-shell center-page">
    <section class="glass-panel profile-hero">
      <div class="hero-cover"></div>
      <div class="hero-content">
        <div class="identity-block">
          <img :src="profileForm.avatar || defaultAvatar" class="hero-avatar" />
          <div>
            <h1>{{ profileForm.nickname || '创作者' }}</h1>
            <p>{{ profileForm.signature || '让每一条作品都拥有更完整的表达。' }}</p>
          </div>
        </div>
        <div class="hero-stats">
          <div class="soft-panel stat-box">
            <strong>{{ works.length }}</strong>
            <span>我的作品</span>
          </div>
          <div class="soft-panel stat-box">
            <strong>{{ favorites.length }}</strong>
            <span>我的收藏</span>
          </div>
          <div class="soft-panel stat-box">
            <strong>{{ follows.length }}</strong>
            <span>我的关注</span>
          </div>
        </div>
      </div>
    </section>

    <div class="center-grid">
      <section class="glass-panel profile-editor">
        <div class="surface-header">
          <div>
            <h2 class="section-title">个人资料</h2>
            <div class="section-subtitle">维护昵称、签名和头像，打造更完整的个人主页展示效果。</div>
          </div>
        </div>

        <el-form :model="profileForm" label-position="top">
          <el-form-item label="昵称">
            <el-input v-model="profileForm.nickname" />
          </el-form-item>
          <el-form-item label="签名">
            <el-input v-model="profileForm.signature" />
          </el-form-item>
          <el-form-item label="头像上传">
            <el-upload :auto-upload="false" :show-file-list="false" :on-change="uploadAvatar">
              <el-button>更换头像</el-button>
            </el-upload>
            <div class="meta-text avatar-tip">当前头像地址：{{ profileForm.avatar || '尚未设置' }}</div>
          </el-form-item>
          <el-button class="gradient-button save-btn" type="primary" @click="saveProfile">保存资料</el-button>
        </el-form>
      </section>

      <section class="glass-panel works-panel">
        <el-tabs>
          <el-tab-pane label="我的作品">
            <div class="grid-auto">
              <VideoCard v-for="item in works" :key="item.id" :video="item" />
            </div>
          </el-tab-pane>
          <el-tab-pane label="我的收藏">
            <div class="grid-auto">
              <VideoCard v-for="item in favorites" :key="item.id" :video="item" />
            </div>
          </el-tab-pane>
          <el-tab-pane label="我的关注">
            <div class="follow-list">
              <router-link v-for="item in follows" :key="item.id" :to="`/profile/${item.id}`" class="follow-item soft-panel">
                <img :src="item.avatar || defaultAvatar" />
                <div>
                  <div class="follow-name">{{ item.nickname }}</div>
                  <div class="meta-text">{{ item.signature || '这个人很酷，还没有签名。' }}</div>
                </div>
              </router-link>
            </div>
          </el-tab-pane>
        </el-tabs>
      </section>
    </div>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { useAuthStore } from '../stores/auth'
import { myFavoritesApi, myWorksApi } from '../api/video'
import { getFollowsApi, getProfileApi, updateProfileApi } from '../api/user'
import { uploadAvatarApi } from '../api/upload'
import VideoCard from '../components/VideoCard.vue'

const authStore = useAuthStore()
const works = ref([])
const favorites = ref([])
const follows = ref([])
const defaultAvatar = 'https://dummyimage.com/100x100/1a2438/ffffff&text=U'
const profileForm = reactive({
  nickname: '',
  signature: '',
  avatar: ''
})

const loadData = async () => {
  works.value = await myWorksApi()
  favorites.value = await myFavoritesApi()
  follows.value = await getFollowsApi()
  const profile = await getProfileApi(authStore.userInfo.id)
  profileForm.nickname = profile.nickname
  profileForm.signature = profile.signature
  profileForm.avatar = profile.avatar
}

const uploadAvatar = async (file) => {
  const res = await uploadAvatarApi(file.raw)
  profileForm.avatar = res.url
}

const saveProfile = async () => {
  await updateProfileApi(profileForm)
  await authStore.fetchMe()
  ElMessage.success('资料已更新')
}

onMounted(loadData)
</script>

<style scoped>
.center-page {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.profile-hero {
  position: relative;
  min-height: 280px;
}

.hero-cover {
  position: absolute;
  inset: 0;
  background:
    radial-gradient(circle at 20% 20%, rgba(60, 214, 255, 0.3), transparent 24%),
    radial-gradient(circle at 78% 10%, rgba(109, 124, 255, 0.32), transparent 24%),
    linear-gradient(135deg, rgba(15, 24, 52, 0.96), rgba(10, 17, 32, 0.88));
}

.hero-content {
  position: relative;
  z-index: 1;
  padding: 34px;
  display: flex;
  justify-content: space-between;
  gap: 24px;
  align-items: end;
}

.identity-block {
  display: flex;
  gap: 18px;
  align-items: center;
}

.hero-avatar {
  width: 104px;
  height: 104px;
  border-radius: 28px;
  object-fit: cover;
  border: 2px solid rgba(255, 255, 255, 0.12);
}

.identity-block h1 {
  margin: 0;
  font-size: 34px;
}

.identity-block p {
  margin: 10px 0 0;
  color: var(--text-2);
}

.hero-stats {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 14px;
  min-width: 360px;
}

.stat-box {
  padding: 18px;
}

.stat-box strong {
  display: block;
  font-size: 28px;
}

.stat-box span {
  color: var(--text-3);
  font-size: 13px;
}

.center-grid {
  display: grid;
  grid-template-columns: 360px minmax(0, 1fr);
  gap: 24px;
}

.profile-editor,
.works-panel {
  padding: 24px;
}

.save-btn {
  width: 100%;
  height: 46px;
}

.avatar-tip {
  margin-top: 10px;
}

.follow-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
  gap: 16px;
}

.follow-item {
  display: flex;
  gap: 14px;
  align-items: center;
  padding: 16px;
}

.follow-item img {
  width: 52px;
  height: 52px;
  border-radius: 50%;
}

.follow-name {
  font-weight: 700;
  margin-bottom: 4px;
}

@media (max-width: 1080px) {
  .center-grid,
  .hero-content {
    grid-template-columns: 1fr;
    display: flex;
    flex-direction: column;
    align-items: stretch;
  }

  .hero-stats {
    min-width: 0;
  }
}

@media (max-width: 768px) {
  .hero-stats {
    grid-template-columns: 1fr;
  }
}
</style>
