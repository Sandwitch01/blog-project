<template>
  <div class="dashboard">
    <div class="container">
      <div class="page-header">
        <h1>仪表盘</h1>
        <p>欢迎回来，{{ userStore.user?.username }}</p>
      </div>

      <!-- 统计卡片 -->
      <div class="stats-grid">
        <div class="stat-card">
          <div class="stat-icon"><el-icon><DocumentCopy /></el-icon></div>
          <div class="stat-content">
            <h3>{{ stats.articleCount }}</h3>
            <p>篇文章</p>
          </div>
        </div>
        <div class="stat-card">
          <div class="stat-icon"><el-icon><View /></el-icon></div>
          <div class="stat-content">
            <h3>{{ stats.totalViews }}</h3>
            <p>总浏览量</p>
          </div>
        </div>
        <div class="stat-card">
          <div class="stat-icon"><el-icon><ChatDotRound /></el-icon></div>
          <div class="stat-content">
            <h3>{{ stats.totalComments }}</h3>
            <p>条评论</p>
          </div>
        </div>
      </div>

      <!-- 文章管理 -->
      <div class="articles-management">
        <div class="section-header">
          <h2>我的文章</h2>
          <router-link to="/article-editor" class="btn-primary">
            <el-icon><Plus /></el-icon>
            新建文章
          </router-link>
        </div>

        <el-table :data="articles" stripe>
          <el-table-column prop="title" label="标题" />
          <el-table-column prop="viewCount" label="浏览" width="80" />
          <el-table-column prop="commentCount" label="评论" width="80" />
          <el-table-column prop="createdAt" label="发布时间" width="180">
            <template #default="{ row }">
              {{ formatDate(row.createdAt) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" width="200">
            <template #default="{ row }">
              <router-link :to="`/article-editor/${row.id}`" class="link-btn">编辑</router-link>
              <el-divider direction="vertical" />
              <a href="#" class="link-btn danger" @click.prevent="handleDeleteArticle(row.id)">删除</a>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useUserStore } from '@/stores/user'
import { articleApi } from '@/api'
import dayjs from 'dayjs'
import { ElMessage, ElMessageBox } from 'element-plus'
import { DocumentCopy, View, ChatDotRound, Plus } from '@element-plus/icons-vue'

const userStore = useUserStore()
const articles = ref([])
const stats = ref({
  articleCount: 0,
  totalViews: 0,
  totalComments: 0
})

const formatDate = (date) => {
  return dayjs(date).format('YYYY-MM-DD HH:mm')
}

const fetchArticles = async () => {
  try {
    const res = await articleApi.getUserArticles({ current: 1, size: 100 })
    if (res.code === 200) {
      articles.value = res.data.records
      stats.value.articleCount = res.data.total
      stats.value.totalViews = articles.value.reduce((sum, a) => sum + a.viewCount, 0)
      stats.value.totalComments = articles.value.reduce((sum, a) => sum + a.commentCount, 0)
    }
  } catch (error) {
    ElMessage.error('加载文章失败')
  }
}

const handleDeleteArticle = (id) => {
  ElMessageBox.confirm('确定要删除此文章吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const res = await articleApi.delete(id)
      if (res.code === 200) {
        ElMessage.success('删除成功')
        fetchArticles()
      } else {
        ElMessage.error(res.message)
      }
    } catch (error) {
      ElMessage.error('删除失败')
    }
  }).catch(() => {})
}

onMounted(() => {
  fetchArticles()
})
</script>

<style scoped lang="less">
.dashboard {
  padding: 40px 0;
  background: var(--light-color);
  min-height: calc(100vh - 200px);

  .page-header {
    margin-bottom: 40px;

    h1 {
      font-size: 32px;
      font-weight: 700;
      color: var(--dark-color);
      margin-bottom: 8px;
    }

    p {
      color: var(--text-light);
      font-size: 15px;
    }
  }

  .stats-grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
    gap: 20px;
    margin-bottom: 40px;

    .stat-card {
      background: white;
      border-radius: 8px;
      padding: 24px;
      display: flex;
      align-items: center;
      gap: 16px;
      box-shadow: var(--shadow);
      transition: all 0.3s;

      &:hover {
        transform: translateY(-4px);
        box-shadow: var(--shadow-md);
      }

      .stat-icon {
        font-size: 32px;
        color: var(--primary-color);
        background: rgba(59, 130, 246, 0.1);
        width: 60px;
        height: 60px;
        border-radius: 8px;
        display: flex;
        align-items: center;
        justify-content: center;
        flex-shrink: 0;
      }

      .stat-content {
        h3 {
          font-size: 24px;
          font-weight: 700;
          color: var(--dark-color);
          margin: 0;
        }

        p {
          color: var(--text-light);
          font-size: 14px;
          margin: 4px 0 0;
        }
      }
    }
  }

  .articles-management {
    background: white;
    border-radius: 8px;
    padding: 24px;
    box-shadow: var(--shadow);

    .section-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 24px;

      h2 {
        font-size: 20px;
        font-weight: 600;
        color: var(--dark-color);
        margin: 0;
      }

      .btn-primary {
        display: inline-flex;
        align-items: center;
        gap: 6px;
        padding: 8px 16px;
        background: var(--primary-color);
        color: white;
        border-radius: 6px;
        font-size: 14px;
        font-weight: 500;
        transition: all 0.3s;
        text-decoration: none;

        &:hover {
          background: var(--primary-dark);
          transform: translateY(-2px);
        }
      }
    }

    :deep(.el-table) {
      .link-btn {
        color: var(--primary-color);
        text-decoration: none;
        cursor: pointer;
        transition: color 0.3s;

        &:hover {
          color: var(--primary-dark);
        }

        &.danger {
          color: var(--danger-color);

          &:hover {
            color: #dc2626;
          }
        }
      }
    }
  }
}
</style>
