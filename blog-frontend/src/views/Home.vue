<template>
  <div class="home">
    <!-- 轮播横幅 -->
    <section class="banner">
      <div class="banner-content">
        <h1>欢迎来到我的博客</h1>
        <p>记录技术、分享知识、分享生活</p>
        <router-link v-if="!userStore.isLoggedIn()" to="/register" class="banner-btn">立即开始</router-link>
      </div>
    </section>

    <!-- 文章列表 -->
    <section class="articles-section">
      <div class="container">
        <div class="section-header">
          <h2>最新文章</h2>
          <p>发现有趣的内容</p>
        </div>

        <div class="articles-container">
          <!-- 加载状态 -->
          <div v-if="loading" class="loading">
            <el-skeleton :rows="5" animated />
          </div>

          <!-- 文章列表 -->
          <div v-else-if="articles.length > 0" class="articles-grid">
            <article v-for="article in articles" :key="article.id" class="article-card">
              <div class="article-cover" v-if="article.coverImage">
                <img :src="article.coverImage" :alt="article.title" />
                <div class="cover-overlay"></div>
              </div>
              <div class="article-body">
                <h3 class="article-title">
                  <router-link :to="`/article/${article.id}`">{{ article.title }}</router-link>
                </h3>
                <p class="article-summary">{{ article.summary }}</p>
                <div class="article-meta">
                  <span class="meta-item">
                    <el-icon><User /></el-icon>
                    {{ article.username }}
                  </span>
                  <span class="meta-item">
                    <el-icon><Calendar /></el-icon>
                    {{ formatDate(article.createdAt) }}
                  </span>
                  <span class="meta-item">
                    <el-icon><View /></el-icon>
                    {{ article.viewCount }}
                  </span>
                  <span class="meta-item">
                    <el-icon><ChatDotRound /></el-icon>
                    {{ article.commentCount }}
                  </span>
                </div>
                <router-link :to="`/article/${article.id}`" class="read-more">阅读全文 →</router-link>
              </div>
            </article>
          </div>

          <!-- 空状态 -->
          <div v-else class="empty-state">
            <el-empty description="暂无文章" />
          </div>
        </div>

        <!-- 分页 -->
        <div v-if="total > 0" class="pagination">
          <el-pagination
            v-model:current-page="currentPage"
            v-model:page-size="pageSize"
            :page-sizes="[10, 20, 30]"
            :total="total"
            layout="total, sizes, prev, pager, next, jumper"
            @change="handlePageChange"
          />
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useUserStore } from '@/stores/user'
import { articleApi } from '@/api'
import dayjs from 'dayjs'
import { User, Calendar, View, ChatDotRound } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'

const userStore = useUserStore()
const articles = ref([])
const loading = ref(false)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const fetchArticles = async () => {
  loading.value = true
  try {
    const res = await articleApi.getList({
      current: currentPage.value,
      size: pageSize.value,
      status: 1
    })
    if (res.code === 200) {
      articles.value = res.data.records
      total.value = res.data.total
    } else {
      ElMessage.error(res.message)
    }
  } catch (error) {
    ElMessage.error('加载文章失败')
  } finally {
    loading.value = false
  }
}

const handlePageChange = () => {
  fetchArticles()
}

const formatDate = (date) => {
  return dayjs(date).format('YYYY-MM-DD')
}

onMounted(() => {
  fetchArticles()
})
</script>

<style scoped lang="less">
.home {
  .banner {
    background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-dark) 100%);
    color: white;
    padding: 80px 20px;
    text-align: center;
    position: relative;
    overflow: hidden;

    &::before {
      content: '';
      position: absolute;
      top: 0;
      left: 0;
      right: 0;
      bottom: 0;
      background: url('data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1440 320"><path fill="rgba(255,255,255,0.05)" fill-opacity="1" d="M0,96L48,112C96,128,192,160,288,165.3C384,171,480,149,576,144C672,139,768,149,864,144C960,139,1056,117,1152,117.3C1248,117,1344,139,1392,149.3L1440,160L1440,0L1392,0C1344,0,1248,0,1152,0C1056,0,960,0,864,0C768,0,672,0,576,0C480,0,384,0,288,0C192,0,96,0,48,0L0,0Z"></path></svg>') no-repeat bottom;
      background-size: cover;
    }

    .banner-content {
      position: relative;
      z-index: 1;

      h1 {
        font-size: 48px;
        font-weight: 700;
        margin-bottom: 15px;
        animation: slideInDown 0.8s ease-out;
      }

      p {
        font-size: 20px;
        margin-bottom: 30px;
        opacity: 0.95;
        animation: slideInUp 0.8s ease-out 0.2s both;
      }

      .banner-btn {
        display: inline-block;
        padding: 12px 36px;
        background: white;
        color: var(--primary-color);
        font-weight: 600;
        border-radius: 8px;
        transition: all 0.3s;
        animation: slideInUp 0.8s ease-out 0.4s both;

        &:hover {
          transform: translateY(-2px);
          box-shadow: 0 10px 20px rgba(0, 0, 0, 0.15);
        }
      }
    }

    @media (max-width: 768px) {
      padding: 50px 20px;

      .banner-content {
        h1 {
          font-size: 32px;
        }

        p {
          font-size: 16px;
        }
      }
    }
  }

  .articles-section {
    padding: 60px 0;
    background: var(--light-color);

    .section-header {
      text-align: center;
      margin-bottom: 50px;

      h2 {
        font-size: 36px;
        color: var(--dark-color);
        margin-bottom: 10px;
        font-weight: 700;
      }

      p {
        font-size: 16px;
        color: var(--text-light);
      }
    }

    .articles-container {
      min-height: 400px;

      .loading {
        padding: 40px 0;
      }

      .articles-grid {
        display: grid;
        grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
        gap: 30px;
        margin-bottom: 40px;

        .article-card {
          background: white;
          border-radius: 12px;
          overflow: hidden;
          box-shadow: var(--shadow);
          transition: all 0.3s;
          cursor: pointer;

          &:hover {
            transform: translateY(-8px);
            box-shadow: var(--shadow-lg);

            .article-cover {
              img {
                transform: scale(1.05);
              }
            }

            .article-title a {
              color: var(--primary-color);
            }
          }

          .article-cover {
            width: 100%;
            height: 200px;
            overflow: hidden;
            background: linear-gradient(135deg, var(--primary-light) 0%, var(--primary-color) 100%);
            position: relative;

            img {
              width: 100%;
              height: 100%;
              object-fit: cover;
              transition: transform 0.3s;
            }

            .cover-overlay {
              position: absolute;
              top: 0;
              left: 0;
              right: 0;
              bottom: 0;
              background: rgba(0, 0, 0, 0.1);
            }
          }

          .article-body {
            padding: 24px;

            .article-title {
              font-size: 18px;
              font-weight: 600;
              margin-bottom: 12px;
              line-height: 1.5;

              a {
                color: var(--text-color);
                transition: color 0.3s;

                &:hover {
                  color: var(--primary-color);
                }
              }
            }

            .article-summary {
              font-size: 14px;
              color: var(--text-light);
              margin-bottom: 16px;
              line-height: 1.6;
              display: -webkit-box;
              -webkit-line-clamp: 2;
              -webkit-box-orient: vertical;
              overflow: hidden;
            }

            .article-meta {
              display: flex;
              flex-wrap: wrap;
              gap: 16px;
              margin-bottom: 16px;
              font-size: 12px;
              color: var(--text-light);

              .meta-item {
                display: flex;
                align-items: center;
                gap: 4px;

                :deep(.el-icon) {
                  font-size: 14px;
                }
              }
            }

            .read-more {
              display: inline-block;
              color: var(--primary-color);
              font-size: 14px;
              font-weight: 500;
              transition: all 0.3s;

              &:hover {
                margin-right: -8px;
              }
            }
          }
        }
      }

      .empty-state {
        padding: 60px 20px;
      }
    }

    .pagination {
      display: flex;
      justify-content: center;
      margin-top: 40px;
    }
  }
}

@keyframes slideInDown {
  from {
    opacity: 0;
    transform: translateY(-30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes slideInUp {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@media (max-width: 768px) {
  .home {
    .articles-section {
      .articles-container {
        .articles-grid {
          grid-template-columns: 1fr;
          gap: 20px;
        }
      }
    }
  }
}
</style>
