<template>
  <div class="comment-form">
    <h3>发表评论</h3>
    <el-form ref="formRef" :model="form" :rules="rules">
      <el-form-item prop="content">
        <el-input
          v-model="form.content"
          placeholder="发表你的看法..."
          type="textarea"
          rows="4"
          maxlength="500"
          show-word-limit
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSubmit" :loading="loading">
          发表评论
        </el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { commentApi } from '@/api'
import { ElMessage } from 'element-plus'

const props = defineProps({
  articleId: {
    type: Number,
    required: true
  }
})

const emit = defineEmits(['submit'])

const formRef = ref(null)
const loading = ref(false)
const form = ref({
  content: ''
})

const rules = {
  content: [
    { required: true, message: '请输入评论内容', trigger: 'blur' },
    { min: 1, max: 500, message: '评论长度 1 到 500', trigger: 'blur' }
  ]
}

const handleSubmit = async () => {
  if (!formRef.value) return

  await formRef.value.validate(async (valid) => {
    if (!valid) return

    loading.value = true
    try {
      const res = await commentApi.add({
        articleId: props.articleId,
        content: form.value.content,
        parentId: null
      })
      if (res.code === 200) {
        ElMessage.success('评论成功')
        form.value.content = ''
        emit('submit')
      } else {
        ElMessage.error(res.message)
      }
    } catch (error) {
      ElMessage.error('评论失败')
    } finally {
      loading.value = false
    }
  })
}
</script>

<style scoped lang="less">
.comment-form {
  background: var(--light-color);
  padding: 20px;
  border-radius: 8px;
  margin-bottom: 24px;

  h3 {
    font-size: 16px;
    font-weight: 600;
    color: var(--dark-color);
    margin-bottom: 16px;
  }

  :deep(.el-form-item) {
    margin-bottom: 16px;

    &:last-child {
      margin-bottom: 0;
    }
  }
}
</style>
