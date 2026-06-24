import { createRouter, createWebHistory } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useAuthStore } from '../stores/auth'

const routes = [
  { path: '/login', component: () => import('../views/LoginView.vue') },
  {
    path: '/',
    component: () => import('../layout/MainLayout.vue'),
    children: [
      { path: '', component: () => import('../views/HomeView.vue') },
      { path: 'video/:id', component: () => import('../views/VideoDetailView.vue') },
      { path: 'upload', component: () => import('../views/UploadView.vue'), meta: { auth: true } },
      { path: 'profile/:id', component: () => import('../views/ProfileView.vue'), meta: { auth: true } },
      { path: 'mine', component: () => import('../views/MyCenterView.vue'), meta: { auth: true } },
      { path: 'review', component: () => import('../views/ReviewView.vue'), meta: { auth: true, roles: ['REVIEWER', 'ADMIN'] } },
      { path: 'admin', component: () => import('../views/AdminView.vue'), meta: { auth: true, roles: ['ADMIN'] } }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach(async (to) => {
  const authStore = useAuthStore()
  if (authStore.token && !authStore.userInfo) {
    await authStore.fetchMe()
  }
  if (to.meta.auth && !authStore.isLogin) {
    ElMessage.warning('请先登录')
    return '/login'
  }
  if (to.meta.roles?.length) {
    const allowed = to.meta.roles.some((role) => authStore.roles.includes(role))
    if (!allowed) {
      ElMessage.error('当前账号无权限访问该页面')
      return '/'
    }
  }
})

export default router
