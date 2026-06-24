<template>
  <div class="page-shell home-page">
    <section class="hero glass-panel">
      <div class="hero-copy">
        <span class="hero-badge">精选内容推荐流</span>
        <h1 class="gradient-text">用更沉浸的方式发现每一条精彩短视频</h1>
        <p class="section-subtitle">
          围绕播放量、点赞、收藏与发布时间构建推荐排序，打造更像真实产品的内容消费体验。
        </p>
        <div class="hero-metrics">
          <div class="metric-card soft-panel">
            <strong>{{ videoPage.total }}</strong>
            <span>内容总量</span>
          </div>
          <div class="metric-card soft-panel">
            <strong>{{ categories.length }}</strong>
            <span>内容分类</span>
          </div>
          <div class="metric-card soft-panel">
            <strong>24h</strong>
            <span>持续更新</span>
          </div>
        </div>
      </div>

      <div class="hero-search soft-panel">
        <div class="search-title">探索灵感</div>
        <div class="search-desc">按标题、标签快速定位你想看的作品</div>
        <div class="hero-actions">
          <el-input v-model="query.keyword" placeholder="搜索标题或标签" @keyup.enter="loadList" />
          <el-button class="gradient-button" @click="loadList">立即搜索</el-button>
        </div>
      </div>
    </section>

    <section class="glass-panel filter-panel">
      <div class="surface-header">
        <div>
          <h2 class="section-title">推荐视频流</h2>
          <div class="section-subtitle">卡片式信息流展示封面、作者、热度与分类，保持统一的商业化视觉。</div>
        </div>
      </div>
      <div class="filter-row">
        <el-button :class="{ 'gradient-button': !query.categoryId }" :type="!query.categoryId ? 'primary' : 'default'" round @click="selectCategory(null)">全部</el-button>
        <el-button
          v-for="item in categories"
          :key="item.id"
          :class="{ 'gradient-button': query.categoryId === item.id }"
          :type="query.categoryId === item.id ? 'primary' : 'default'"
          round
          @click="selectCategory(item.id)"
        >
          {{ item.name }}
        </el-button>
      </div>
    </section>

    <section>
      <div class="grid-auto">
        <VideoCard v-for="item in videoPage.records" :key="item.id" :video="item" />
      </div>
      <div class="pager">
        <el-pagination
          background
          layout="prev, pager, next"
          :total="videoPage.total"
          :page-size="query.pageSize"
          v-model:current-page="query.pageNum"
          @current-change="loadList"
        />
      </div>
    </section>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { getCategoriesApi, getVideoListApi } from '../api/video'
import VideoCard from '../components/VideoCard.vue'

const categories = ref([])
const videoPage = ref({ total: 0, records: [] })
const query = reactive({
  keyword: '',
  categoryId: null,
  pageNum: 1,
  pageSize: 12
})

const loadList = async () => {
  videoPage.value = await getVideoListApi(query)
}

const selectCategory = (categoryId) => {
  query.categoryId = categoryId
  query.pageNum = 1
  loadList()
}

onMounted(async () => {
  categories.value = await getCategoriesApi()
  loadList()
})
</script>

<style scoped>
.home-page {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.hero {
  display: grid;
  grid-template-columns: minmax(0, 1.4fr) 360px;
  gap: 24px;
  padding: 30px;
}

.hero-copy h1 {
  margin: 16px 0 14px;
  font-size: 46px;
  line-height: 1.15;
}

.hero-metrics {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 14px;
  margin-top: 28px;
}

.metric-card {
  padding: 18px;
}

.metric-card strong {
  display: block;
  font-size: 26px;
  margin-bottom: 8px;
}

.metric-card span {
  color: var(--text-3);
  font-size: 13px;
}

.hero-search {
  padding: 22px;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.search-title {
  font-size: 20px;
  font-weight: 700;
}

.search-desc {
  color: var(--text-3);
  margin-top: 8px;
  line-height: 1.7;
}

.hero-actions {
  display: flex;
  flex-direction: column;
  gap: 12px;
  margin-top: 24px;
}

.filter-panel {
  padding: 26px;
}

.filter-row {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
}

.pager {
  margin-top: 28px;
  display: flex;
  justify-content: center;
}

@media (max-width: 1080px) {
  .hero {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .hero {
    padding: 22px;
  }

  .hero-copy h1 {
    font-size: 34px;
  }

  .hero-metrics {
    grid-template-columns: 1fr;
  }
}
</style>
