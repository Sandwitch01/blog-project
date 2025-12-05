<template>
  <div class="article-editor">
    <div class="container">
      <div class="editor-header">
        <h1>{{ isEdit ? '编辑文章' : '发布文章' }}</h1>
      </div>

      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="输入文章标题" />
        </el-form-item>

        <el-form-item label="摘要" prop="summary">
          <el-input
            v-model="form.summary"
            placeholder="输入文章摘要（可选）"
            type="textarea"
            rows="3"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>

        <el-form-item label="内容" prop="content">
          <div class="editor-container">
            <div class="editor-tabs">
              <button
                :class="{ active: activeTab === 'edit' }"
                @click="activeTab = 'edit'"
              >
                编辑
              </button>
              <button
                :class="{ active: activeTab === 'preview' }"
                @click="activeTab = 'preview'"
              >
                预览
              </button>
            </div>

            <div v-if="activeTab === 'edit'" class="editor-edit">
              <el-input
                v-model="form.content"
                placeholder="使用 Markdown 格式编写内容..."
                type="textarea"
                rows="20"
              />
            </div>

            <div v-else class="editor-preview">
              <div v-html="parseMarkdown(form.content)" class="markdown-body"></div>
            </div>
          </div>
        </el-form-item>

        <el-form-item label="封面图片" prop="coverImage">
          <el-input v-model="form.coverImage" placeholder="输入图片 URL" />
        </el-form-item>

        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status">
            <el-option label="草稿" :value="0" />
            <el-option label="发布" :value="1" />
          </el-select>
        </el-form-item>

        <el-form-item label="可见性" prop="isPublic">
          <el-select v-model="form.isPublic">
            <el-option label="公开" :value="1" />
            <el-option label="私密" :value="0" />
          </el-select>
        </el-form-item>

        <el-form-item>
          <el-button
            type="primary"
            :loading="loading"
            @click="handleSubmit"
          >
            {{ isEdit ? '更新文章' : '发布文章' }}
          </el-button>
          <el-button @click="$router.back()">返回</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { articleApi } from '@/api'
import { marked } from 'marked'
import hljs from 'highlight.js'
import 'highlight.js/styles/atom-one-dark.css'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()

const formRef = ref(null)
const loading = ref(false)
const activeTab = ref('edit')
const isEdit = ref(false)

const form = ref({
  title: '',
  summary: '',
  content: '',
  coverImage: '',
  status: 1,
  isPublic: 1,
  categoryIds: [],
  tagIds: []
})

const rules = {
  title: [{ required: true, message: '请输入文章标题', trigger: 'blur' }],
  content: [{ required: true, message: '请输入文章内容', trigger: 'blur' }]
}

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

const handleSubmit = async () => {
  if (!formRef.value) return

  await formRef.value.validate(async (valid) => {
    if (!valid) return

    loading.value = true
    try {
      let res
      if (isEdit.value) {
        res = await articleApi.update(route.params.id, form.value)
      } else {
        res = await articleApi.create(form.value)
      }

      if (res.code === 200) {
        ElMessage.success(isEdit.value ? '更新成功' : '发布成功')
        router.push('/dashboard')
      } else {
        ElMessage.error(res.message)
      }
    } catch (error) {
      ElMessage.error('操作失败，请重试')
    } finally {
      loading.value = false
    }
  })
}

const fetchArticle = async () => {
  try {
    const res = await articleApi.getDetail(route.params.id)
    if (res.code === 200) {
      form.value = {
        title: res.data.title,
        summary: res.data.summary,
        content: res.data.content,
        coverImage: res.data.coverImage,
        status: res.data.status,
        isPublic: res.data.isPublic,
        categoryIds: [],
        tagIds: []
      }
    }
  } catch (error) {
    ElMessage.error('加载文章失败')
  }
}

onMounted(() => {
  if (route.params.id) {
    isEdit.value = true
    fetchArticle()
  }
})
</script>

<style scoped lang="less">
.article-editor {
  padding: 40px 0;
  background: var(--light-color);
  min-height: calc(100vh - 200px);

  .editor-header {
    margin-bottom: 30px;

    h1 {
      font-size: 28px;
      font-weight: 700;
      color: var(--dark-color);
    }
  }

  :deep(.el-form) {
    background: white;
    padding: 30px;
    border-radius: 8px;
    box-shadow: var(--shadow);

    .el-form-item {
      margin-bottom: 24px;
    }

    .el-input__wrapper {
      padding: 8px 12px;
    }
  }

  .editor-container {
    border: 1px solid var(--border-color);
    border-radius: 6px;
    overflow: hidden;

    .editor-tabs {
      display: flex;
      border-bottom: 1px solid var(--border-color);
      background: var(--light-color);

      button {
        flex: 1;
        padding: 12px;
        border: none;
        background: transparent;
        cursor: pointer;
        font-size: 14px;
        font-weight: 500;
        color: var(--text-light);
        transition: all 0.3s;

        &.active {
          color: var(--primary-color);
          border-bottom: 2px solid var(--primary-color);
          margin-bottom: -1px;
        }

        &:hover:not(.active) {
          background: rgba(59, 130, 246, 0.05);
        }
      }
    }

    .editor-edit {
      :deep(.el-textarea__inner) {
        min-height: 400px;
        font-family: 'Monaco', 'Menlo', 'Ubuntu Mono', monospace;
      }
    }

    .editor-preview {
      padding: 20px;
      max-height: 500px;
      overflow-y: auto;
      background: white;

      :deep(.markdown-body) {
        h1, h2, h3 {
          margin-top: 16px;
          margin-bottom: 12px;
        }

        code {
          background: #f5f5f5;
          padding: 2px 6px;
          border-radius: 3px;
        }

        pre {
          background: #282c34;
          padding: 12px;
          border-radius: 6px;
          overflow-x: auto;
          margin: 12px 0;
        }
      }
    }
  }
}
</style>
