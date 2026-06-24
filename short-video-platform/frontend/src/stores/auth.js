import { defineStore } from 'pinia'
import { meApi } from '../api/auth'

const roleWeight = ['USER', 'REVIEWER', 'ADMIN']

export const useAuthStore = defineStore('auth', {
  state: () => ({
    token: localStorage.getItem('token') || '',
    userInfo: JSON.parse(localStorage.getItem('userInfo') || 'null')
  }),
  getters: {
    isLogin: (state) => !!state.token,
    roles: (state) => state.userInfo?.roles || [],
    roleLevel() {
      return Math.max(...this.roles.map((item) => roleWeight.indexOf(item)), 0)
    }
  },
  actions: {
    setAuth(payload) {
      this.token = payload.token
      this.userInfo = payload.userInfo
      localStorage.setItem('token', payload.token)
      localStorage.setItem('userInfo', JSON.stringify(payload.userInfo))
    },
    async fetchMe() {
      if (!this.token) return
      this.userInfo = await meApi()
      localStorage.setItem('userInfo', JSON.stringify(this.userInfo))
    },
    logout() {
      this.token = ''
      this.userInfo = null
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
    }
  }
})
