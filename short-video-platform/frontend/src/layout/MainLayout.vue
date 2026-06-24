<template>
  <div class="layout-shell">
    <header class="topbar">
      <div class="page-shell bar-inner glass-panel">
        <router-link to="/" class="brand">
          <span class="brand-logo">S</span>
          <div>
            <div class="brand-title">星潮短视频</div>
            <div class="brand-sub">内容创作与分发平台</div>
          </div>
        </router-link>

        <nav class="nav-actions">
          <router-link v-for="item in navItems" :key="item.path" :to="item.path" class="nav-link" active-class="is-active">
            {{ item.label }}
          </router-link>
        </nav>

        <div class="user-zone">
          <router-link v-if="!authStore.isLogin" to="/login" class="user-pill login-pill">立即登录</router-link>
          <template v-else>
            <router-link to="/mine" class="user-pill profile-pill">
              <span class="avatar-dot">{{ (authStore.userInfo?.nickname || 'U').slice(0, 1) }}</span>
              <div>
                <div class="user-name">{{ authStore.userInfo?.nickname }}</div>
                <div class="user-role">{{ roleText }}</div>
              </div>
            </router-link>
            <a href="javascript:;" class="logout-link" @click="logout">退出</a>
          </template>
        </div>
      </div>
    </header>

    <main class="main">
      <router-view />
    </main>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '../stores/auth'

const authStore = useAuthStore()
const router = useRouter()

const showReviewer = computed(() => authStore.roles.includes('REVIEWER') || authStore.roles.includes('ADMIN'))
const showAdmin = computed(() => authStore.roles.includes('ADMIN'))

const navItems = computed(() => {
  const list = [
    { label: '发现', path: '/' },
    { label: '创作台', path: '/upload' }
  ]
  if (showReviewer.value) list.push({ label: '审核中心', path: '/review' })
  if (showAdmin.value) list.push({ label: '管理后台', path: '/admin' })
  return list
})

const roleText = computed(() => {
  if (authStore.roles.includes('ADMIN')) return '管理员'
  if (authStore.roles.includes('REVIEWER')) return '审核员'
  return '创作者'
})

const logout = () => {
  authStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.layout-shell {
  min-height: 100vh;
}

.topbar {
  position: sticky;
  top: 14px;
  z-index: 30;
  padding-top: 14px;
}

.bar-inner {
  height: 88px;
  display: grid;
  grid-template-columns: auto 1fr auto;
  align-items: center;
  padding: 0 20px;
  border-radius: 26px;
}

.brand {
  display: flex;
  align-items: center;
  gap: 14px;
}

.brand-logo {
  width: 48px;
  height: 48px;
  display: grid;
  place-items: center;
  border-radius: 16px;
  font-size: 22px;
  font-weight: 800;
  color: #fff;
  background: linear-gradient(135deg, var(--primary), var(--primary-2), var(--primary-3));
  box-shadow: 0 16px 30px rgba(85, 117, 255, 0.34);
}

.brand-title {
  font-size: 22px;
  font-weight: 800;
}

.brand-sub {
  color: var(--text-3);
  font-size: 12px;
}

.nav-actions {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  padding: 0 18px;
}

.nav-link {
  padding: 12px 16px;
  border-radius: 14px;
  color: var(--text-3);
  transition: all 0.2s ease;
}

.nav-link:hover {
  color: #fff;
  background: rgba(255, 255, 255, 0.05);
}

.nav-link.is-active {
  color: #fff;
  background: linear-gradient(135deg, rgba(109, 124, 255, 0.22), rgba(60, 214, 255, 0.16));
  box-shadow: inset 0 0 0 1px rgba(130, 180, 255, 0.18);
}

.user-zone {
  display: flex;
  align-items: center;
  gap: 12px;
}

.user-pill {
  display: flex;
  align-items: center;
  gap: 12px;
  min-width: 160px;
  padding: 10px 14px;
  border-radius: 18px;
  background: rgba(255, 255, 255, 0.05);
  border: 1px solid rgba(255, 255, 255, 0.08);
}

.login-pill {
  justify-content: center;
  min-width: 122px;
  background: linear-gradient(135deg, rgba(109, 124, 255, 0.24), rgba(60, 214, 255, 0.18));
}

.profile-pill:hover,
.login-pill:hover {
  background: rgba(255, 255, 255, 0.09);
}

.avatar-dot {
  width: 38px;
  height: 38px;
  display: grid;
  place-items: center;
  border-radius: 50%;
  background: linear-gradient(135deg, #6d7cff, #3cd6ff);
  font-weight: 700;
}

.user-name {
  font-size: 14px;
  font-weight: 700;
}

.user-role {
  font-size: 12px;
  color: var(--text-3);
}

.logout-link {
  color: var(--text-3);
  padding: 10px 0;
}

.logout-link:hover {
  color: #fff;
}

.main {
  padding: 30px 0 44px;
}

@media (max-width: 1080px) {
  .bar-inner {
    height: auto;
    grid-template-columns: 1fr;
    gap: 16px;
    padding: 18px;
  }

  .nav-actions {
    flex-wrap: wrap;
    padding: 0;
  }

  .user-zone {
    justify-content: space-between;
  }
}

@media (max-width: 640px) {
  .user-zone {
    flex-direction: column;
    align-items: stretch;
  }

  .user-pill {
    width: 100%;
  }
}
</style>
