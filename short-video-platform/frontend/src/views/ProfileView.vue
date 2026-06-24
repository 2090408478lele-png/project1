<template>
  <div class="page-shell">
    <div class="glass-panel profile-panel">
      <div class="profile-head">
        <img :src="profile.avatar || defaultAvatar" />
        <div>
          <h1>{{ profile.nickname }}</h1>
          <p>{{ profile.signature || '这个人很酷，还没有签名。' }}</p>
          <div class="meta-text">关注 {{ profile.followCount }} · 粉丝 {{ profile.fanCount }} · 作品 {{ profile.worksCount }}</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted, ref, watch } from 'vue'
import { useRoute } from 'vue-router'
import { getProfileApi } from '../api/user'

const route = useRoute()
const profile = ref({})
const defaultAvatar = 'https://dummyimage.com/100x100/1a2438/ffffff&text=U'

const loadProfile = async () => {
  profile.value = await getProfileApi(route.params.id)
}

watch(() => route.params.id, loadProfile)
onMounted(loadProfile)
</script>

<style scoped>
.profile-panel {
  padding: 28px;
}

.profile-head {
  display: flex;
  align-items: center;
  gap: 20px;
}

.profile-head img {
  width: 96px;
  height: 96px;
  border-radius: 50%;
}

.profile-head p {
  color: var(--subtext);
}
</style>
