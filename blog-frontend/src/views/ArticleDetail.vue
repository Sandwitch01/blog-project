<template>
  <div class="article-detail">
    <div class="container">
      <article-detail-header
        v-if="!loading"
        :article="article"
      />

      <div class="article-content-wrapper">
        <main class="article-main">
          <!-- 加载状态 -->
          <div v-if="loading" class="loading">
            <el-skeleton :rows="10" animated />
          </div>

          <!-- 文章内容 -->
          <div v-else-if="article" class="article-content">
            <div v-html="parseMarkdown(article.content)" class="markdown-body"></div>
          </div>

          <!-- 评论区 -->
          <div v-if="article" class="comments-section">
            <h2 class="comments-title">评论 ({{ article.commentCount }})</h2>

            <!-- 发表评论 -->
            <comment-form
              v-if="userStore.isLoggedIn()"
              :article-id="article.id"
              @submit="handleAddComment"
            />

            <!-- 评论列表 -->
            <comment-list
              :comments="comments"
              @delete="handleDeleteComment"
            />
          </div>
        </main>

        <!-- 侧边栏 -->
        <aside class="article-sidebar">
          <div class="sidebar-widget">
            <h3>文章信息</h3>
            <div class="info-item">
              <span>作者:</span>
              <strong>{{ article?.username }}</strong>
            </div>
            <div class="info-item">
              <span>发布时间:</span>
              <strong>{{ formatDate(article?.createdAt) }}</strong>
            </div>
            <div class="info-item">
              <span>浏览量:</span>
              <strong>{{ article?.viewCount }}</strong>
            </div>
            <div class="info-item">
              <span>评论数:</span>
              <strong>{{ article?.commentCount }}</strong>
            </div>
          </div>
        </aside>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { articleApi, commentApi } from '@/api'
import dayjs from 'dayjs'
import { marked } from 'marked'
import hljs from 'highlight.js'
import 'highlight.js/styles/atom-one-dark.css'
import ArticleDetailHeader from '@/components/common/ArticleDetailHeader.vue'
import CommentForm from '@/components/common/CommentForm.vue'
import CommentList from '@/components/common/CommentList.vue'
import { ElMessage } from 'element-plus'

const route = useRoute()
const userStore = useUserStore()

const article = ref(null)
const comments = ref([])
const loading = ref(false)

const parseMarkdown = (content) => {
  marked.setOptions({
    breaks: true,
    gfm: true,
    highlight: (code, lang) => {
      if (lang && hljs.getLanguage(lang)) {
        return hljs.highlight(code, { language: lang }).value
      }
      return hljs.highlightAuto(code).value
    }
  })
  return marked(content)
}

const formatDate = (date) => {
  return dayjs(date).format('YYYY年MM月DD日 HH:mm')
}

const fetchArticleDetail = async () => {
  loading.value = true
  try {
    const res = await articleApi.getDetail(route.params.id)
    if (res.code === 200) {
      article.value = res.data
    } else {
      ElMessage.error(res.message)
    }
  } catch (error) {
    ElMessage.error('加载文章失败')
  } finally {
    loading.value = false
  }
}

const fetchComments = async () => {
  try {
    const res = await commentApi.getList(route.params.id)
    if (res.code === 200) {
      comments.value = res.data
    }
  } catch (error) {
    console.error('加载评论失败')
  }
}

const handleAddComment = () => {
  fetchComments()
  if (article.value) {
    article.value.commentCount += 1
  }
}

const handleDeleteComment = (commentId) => {
  const index = comments.value.findIndex(c => c.id === commentId)
  if (index > -1) {
    comments.value.splice(index, 1)
    if (article.value) {
      article.value.commentCount -= 1
    }
  }
}

onMounted(() => {
  fetchArticleDetail()
  fetchComments()
})
</script>

<style scoped lang="less">
.article-detail {
  background: var(--light-color);
  padding: 40px 0;
  min-height: calc(100vh - 200px);

  .article-content-wrapper {
    display: grid;
    grid-template-columns: 1fr 300px;
    gap: 30px;

    .article-main {
      .loading {
        padding: 40px 0;
      }

      .article-content {
        background: white;
        border-radius: 8px;
        padding: 40px;
        line-height: 1.8;
        box-shadow: var(--shadow);

        :deep(.markdown-body) {
          h1, h2, h3, h4, h5, h6 {
            margin-top: 24px;
            margin-bottom: 16px;
            font-weight: 600;
            line-height: 1.25;
          }

          h1 {
            font-size: 32px;
            border-bottom: 2px solid var(--border-color);
            padding-bottom: 10px;
          }

          h2 {
            font-size: 24px;
          }

          h3 {
            font-size: 20px;
          }

          p {
            margin-bottom: 16px;
          }

          ul, ol {
            margin: 16px 0 16px 20px;

            li {
              margin-bottom: 8px;
            }
          }

          code {
            background: #f5f5f5;
            padding: 2px 6px;
            border-radius: 3px;
            font-family: 'Monaco', 'Menlo', 'Ubuntu Mono', monospace;
            font-size: 0.9em;
          }

          pre {
            background: #282c34;
            border-radius: 6px;
            padding: 16px;
            overflow-x: auto;
            margin: 16px 0;

            code {
              background: transparent;
              padding: 0;
              color: #abb2bf;
            }
          }

          blockquote {
            border-left: 4px solid var(--primary-color);
            margin: 16px 0;
            padding-left: 16px;
            color: var(--text-light);
            font-style: italic;
          }

          img {
            max-width: 100%;
            border-radius: 6px;
            margin: 16px 0;
          }

          table {
            border-collapse: collapse;
            width: 100%;
            margin: 16px 0;

            th, td {
              border: 1px solid var(--border-color);
              padding: 12px;
              text-align: left;
            }

            th {
              background: var(--light-color);
              font-weight: 600;
            }
          }

          a {
            color: var(--primary-color);
            text-decoration: underline;

            &:hover {
              color: var(--primary-dark);
            }
          }
        }
      }

      .comments-section {
        background: white;
        border-radius: 8px;
        padding: 30px;
        margin-top: 30px;
        box-shadow: var(--shadow);

        .comments-title {
          font-size: 20px;
          font-weight: 600;
          margin-bottom: 24px;
          color: var(--dark-color);
        }
      }
    }

    .article-sidebar {
      position: sticky;
      top: 80px;
      height: fit-content;

      .sidebar-widget {
        background: white;
        border-radius: 8px;
        padding: 20px;
        box-shadow: var(--shadow);

        h3 {
          font-size: 16px;
          font-weight: 600;
          margin-bottom: 16px;
          color: var(--dark-color);
        }

        .info-item {
          display: flex;
          justify-content: space-between;
          padding: 10px 0;
          border-bottom: 1px solid var(--border-color);
          font-size: 14px;

          &:last-child {
            border-bottom: none;
          }

          span {
            color: var(--text-light);
          }

          strong {
            color: var(--dark-color);
          }
        }
      }
    }
  }
}

@media (max-width: 1024px) {
  .article-detail {
    .article-content-wrapper {
      grid-template-columns: 1fr;

      .article-sidebar {
        position: relative;
        top: 0;

        .sidebar-widget {
          display: grid;
          grid-template-columns: repeat(4, 1fr);
          gap: 10px;
        }
      }
    }
  }
}

@media (max-width: 768px) {
  .article-detail {
    padding: 20px 0;

    .article-content-wrapper {
      .article-main {
        .article-content {
          padding: 20px;
        }

        .comments-section {
          padding: 20px;
        }
      }

      .article-sidebar {
        .sidebar-widget {
          grid-template-columns: repeat(2, 1fr);
        }
      }
    }
  }
}
</style>
