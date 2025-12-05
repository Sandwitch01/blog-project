<template>
  <div class="article-detail-header">
    <div class="header-cover">
      <img v-if="article.coverImage" :src="article.coverImage" :alt="article.title" />
      <div v-else class="default-cover"></div>
      <div class="cover-overlay"></div>
    </div>
    <div class="header-content">
      <h1>{{ article.title }}</h1>
      <div class="article-info">
        <el-avatar :src="defaultAvatar" :size="40" />
        <div class="author-info">
          <p class="author-name">{{ article.username }}</p>
          <div class="meta">
            <span><el-icon><Calendar /></el-icon> {{ formatDate(article.createdAt) }}</span>
            <span><el-icon><View /></el-icon> {{ article.viewCount }} 阅读</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import dayjs from 'dayjs'
import { Calendar, View } from '@element-plus/icons-vue'

defineProps({
  article: {
    type: Object,
    required: true
  }
})

const defaultAvatar = 'https://via.placeholder.com/40'

const formatDate = (date) => {
  return dayjs(date).format('YYYY年MM月DD日')
}
</script>

<style scoped lang="less">
.article-detail-header {
  margin-bottom: 30px;
  border-radius: 8px;
  overflow: hidden;
  background: white;
  box-shadow: var(--shadow);

  .header-cover {
    position: relative;
    width: 100%;
    height: 400px;
    overflow: hidden;

    img {
      width: 100%;
      height: 100%;
      object-fit: cover;
    }

    .default-cover {
      width: 100%;
      height: 100%;
      background: linear-gradient(135deg, var(--primary-light) 0%, var(--primary-color) 100%);
    }

    .cover-overlay {
      position: absolute;
      top: 0;
      left: 0;
      right: 0;
      bottom: 0;
      background: rgba(0, 0, 0, 0.3);
    }
  }

  .header-content {
    padding: 40px;
    position: relative;
    z-index: 1;

    h1 {
      font-size: 32px;
      font-weight: 700;
      color: var(--dark-color);
      margin: 0 0 20px;
      line-height: 1.4;
    }

    .article-info {
      display: flex;
      align-items: center;
      gap: 12px;

      .author-info {
        .author-name {
          margin: 0;
          font-weight: 600;
          color: var(--dark-color);
        }

        .meta {
          display: flex;
          gap: 16px;
          font-size: 12px;
          color: var(--text-light);
          margin-top: 4px;

          span {
            display: flex;
            align-items: center;
            gap: 4px;
          }
        }
      }
    }
  }
}

@media (max-width: 768px) {
  .article-detail-header {
    .header-cover {
      height: 250px;
    }

    .header-content {
      padding: 20px;

      h1 {
        font-size: 24px;
      }
    }
  }
}
</style>
