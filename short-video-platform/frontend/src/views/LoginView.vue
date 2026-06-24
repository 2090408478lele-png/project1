<template>
  <div class="login-page">
    <div class="login-card glass-panel">
      <div class="hero">
        <h1>星潮短视频平台</h1>
        <p>适合课程答辩展示的完整短视频分享系统，支持普通用户、审核员、管理员多角色业务流。</p>
      </div>
      <el-tabs v-model="activeName">
        <el-tab-pane label="登录" name="login">
          <el-form :model="loginForm" @submit.prevent>
            <el-form-item>
              <el-input v-model="loginForm.username" placeholder="请输入用户名" />
            </el-form-item>
            <el-form-item>
              <el-input v-model="loginForm.password" placeholder="请输入密码" show-password />
            </el-form-item>
            <el-button type="primary" class="full-btn" @click="handleLogin">登录</el-button>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="注册" name="register">
          <el-form :model="registerForm" @submit.prevent>
            <el-form-item>
              <el-input v-model="registerForm.username" placeholder="设置用户名" />
            </el-form-item>
            <el-form-item>
              <el-input v-model="registerForm.nickname" placeholder="设置昵称" />
            </el-form-item>
            <el-form-item>
              <el-input v-model="registerForm.password" placeholder="设置密码" show-password />
            </el-form-item>
            <el-button type="primary" class="full-btn" @click="handleRegister">注册并登录</el-button>
          </el-form>
        </el-tab-pane>
      </el-tabs>
      <div class="tips">
        <div>普通用户：`student / 123456`</div>
        <div>审核员：`reviewer / 123456`</div>
        <div>管理员：`admin / 123456`</div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
import { loginApi, registerApi } from '../api/auth'
import { useAuthStore } from '../stores/auth'

const router = useRouter()
const authStore = useAuthStore()
const activeName = ref('login')
const loginForm = reactive({ username: 'student', password: '123456' })
const registerForm = reactive({ username: '', nickname: '', password: '' })

const enterSystem = async (payload) => {
  authStore.setAuth(payload)
  ElMessage.success('欢迎回来')
  router.push('/')
}

const handleLogin = async () => {
  const data = await loginApi(loginForm)
  enterSystem(data)
}

const handleRegister = async () => {
  await registerApi(registerForm)
  const data = await loginApi({ username: registerForm.username, password: registerForm.password })
  enterSystem(data)
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: grid;
  place-items: center;
  padding: 20px;
}

.login-card {
  width: min(980px, 100%);
  display: grid;
  grid-template-columns: 1.1fr 0.9fr;
  gap: 32px;
  padding: 36px;
}

.hero h1 {
  font-size: 42px;
  margin: 0 0 12px;
}

.hero p {
  margin: 0;
  color: var(--subtext);
  line-height: 1.8;
}

.full-btn {
  width: 100%;
  height: 44px;
}

.tips {
  color: var(--subtext);
  line-height: 1.9;
}

@media (max-width: 900px) {
  .login-card {
    grid-template-columns: 1fr;
  }
}
</style>
