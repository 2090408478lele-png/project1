<template>
  <div class="page-shell admin-page">
    <section class="glass-panel admin-hero">
      <div>
        <span class="hero-badge">Management Console</span>
        <h1 class="gradient-text">专业化后台管理与内容治理工作区</h1>
        <p class="section-subtitle">整合数据概览、用户管理、视频管理、分类管理、评论治理与审核记录展示。</p>
      </div>
    </section>

    <div class="stats-grid">
      <div class="glass-panel stat-card">
        <span class="meta-text">用户总数</span>
        <strong>{{ dashboard.userCount || 0 }}</strong>
      </div>
      <div class="glass-panel stat-card">
        <span class="meta-text">视频总数</span>
        <strong>{{ dashboard.videoCount || 0 }}</strong>
      </div>
      <div class="glass-panel stat-card">
        <span class="meta-text">待审核数量</span>
        <strong>{{ dashboard.pendingCount || 0 }}</strong>
      </div>
      <div class="glass-panel stat-card">
        <span class="meta-text">评论数量</span>
        <strong>{{ dashboard.commentCount || 0 }}</strong>
      </div>
    </div>

    <section class="glass-panel admin-panel">
      <el-tabs>
        <el-tab-pane label="用户管理">
          <el-table :data="users.records">
            <el-table-column prop="id" label="ID" width="80" />
            <el-table-column prop="username" label="用户名" />
            <el-table-column prop="nickname" label="昵称" />
            <el-table-column prop="status" label="状态">
              <template #default="{ row }">
                <el-tag :type="row.status === 1 ? 'success' : 'danger'">{{ row.status === 1 ? '正常' : '禁用' }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="140">
              <template #default="{ row }">
                <el-button size="small" @click="changeUserStatus(row, row.status === 1 ? 0 : 1)">
                  {{ row.status === 1 ? '禁用' : '启用' }}
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>

        <el-tab-pane label="视频管理">
          <el-table :data="videos.records">
            <el-table-column prop="title" label="标题" />
            <el-table-column prop="authorName" label="作者" />
            <el-table-column prop="categoryName" label="分类" />
            <el-table-column prop="auditStatus" label="审核状态" />
            <el-table-column prop="playCount" label="播放量" />
            <el-table-column label="操作" width="120">
              <template #default="{ row }">
                <el-popconfirm title="确认删除该视频？" @confirm="removeVideo(row.id)">
                  <template #reference>
                    <el-button size="small" type="danger">删除</el-button>
                  </template>
                </el-popconfirm>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>

        <el-tab-pane label="分类管理">
          <div class="category-row">
            <el-input v-model="categoryForm.name" placeholder="分类名称" />
            <el-input-number v-model="categoryForm.sort" :min="0" />
            <el-button class="gradient-button" type="primary" @click="saveCategory">保存分类</el-button>
          </div>
          <el-table :data="categories">
            <el-table-column prop="name" label="分类名称" />
            <el-table-column prop="sort" label="排序" />
            <el-table-column prop="status" label="状态" />
            <el-table-column label="操作" width="160">
              <template #default="{ row }">
                <el-button size="small" @click="editCategory(row)">编辑</el-button>
                <el-button size="small" type="danger" @click="removeCategory(row.id)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>

        <el-tab-pane label="评论管理">
          <el-table :data="comments.records">
            <el-table-column prop="nickname" label="用户" />
            <el-table-column prop="content" label="评论内容" />
            <el-table-column prop="createdAt" label="时间" />
            <el-table-column label="操作" width="120">
              <template #default="{ row }">
                <el-button size="small" type="danger" @click="removeComment(row.id)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>

        <el-tab-pane label="审核记录">
          <el-table :data="auditRecords.records">
            <el-table-column prop="videoId" label="视频ID" />
            <el-table-column prop="reviewerId" label="审核员ID" />
            <el-table-column prop="auditStatus" label="结果" />
            <el-table-column prop="auditRemark" label="审核意见" />
            <el-table-column prop="createdAt" label="时间" />
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </section>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import {
  adminCategoriesApi,
  adminCommentsApi,
  adminUsersApi,
  adminVideosApi,
  auditRecordsApi,
  dashboardApi,
  deleteCategoryApi,
  deleteCommentApi,
  deleteVideoApi,
  saveCategoryApi,
  updateUserStatusApi
} from '../api/admin'

const dashboard = ref({})
const users = ref({ records: [] })
const videos = ref({ records: [] })
const comments = ref({ records: [] })
const auditRecords = ref({ records: [] })
const categories = ref([])
const categoryForm = reactive({ id: null, name: '', sort: 0, status: 1 })

const loadAll = async () => {
  dashboard.value = await dashboardApi()
  users.value = await adminUsersApi({ pageNum: 1, pageSize: 20 })
  videos.value = await adminVideosApi({ pageNum: 1, pageSize: 20 })
  comments.value = await adminCommentsApi({ pageNum: 1, pageSize: 20 })
  auditRecords.value = await auditRecordsApi({ pageNum: 1, pageSize: 20 })
  categories.value = await adminCategoriesApi()
}

const changeUserStatus = async (row, status) => {
  await updateUserStatusApi({ userId: row.id, status })
  ElMessage.success('用户状态已更新')
  loadAll()
}

const removeVideo = async (id) => {
  await deleteVideoApi(id)
  ElMessage.success('视频已删除')
  loadAll()
}

const editCategory = (row) => {
  categoryForm.id = row.id
  categoryForm.name = row.name
  categoryForm.sort = row.sort
  categoryForm.status = row.status
}

const saveCategory = async () => {
  await saveCategoryApi(categoryForm)
  categoryForm.id = null
  categoryForm.name = ''
  categoryForm.sort = 0
  categoryForm.status = 1
  ElMessage.success('分类已保存')
  loadAll()
}

const removeCategory = async (id) => {
  await deleteCategoryApi(id)
  ElMessage.success('分类已删除')
  loadAll()
}

const removeComment = async (id) => {
  await deleteCommentApi(id)
  ElMessage.success('评论已删除')
  loadAll()
}

onMounted(loadAll)
</script>

<style scoped>
.admin-page {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.admin-hero,
.admin-panel {
  padding: 26px;
}

.admin-hero h1 {
  margin: 14px 0;
  font-size: 40px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.stat-card {
  padding: 22px;
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.stat-card strong {
  font-size: 34px;
}

.category-row {
  display: flex;
  gap: 12px;
  margin-bottom: 16px;
}

@media (max-width: 1080px) {
  .stats-grid {
    grid-template-columns: 1fr 1fr;
  }
}

@media (max-width: 768px) {
  .stats-grid,
  .category-row {
    grid-template-columns: 1fr;
    display: grid;
  }
}
</style>
