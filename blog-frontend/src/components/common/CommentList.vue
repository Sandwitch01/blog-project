<template>
  <div class="comment-list">
    <div v-if="comments.length === 0" class="empty-comments">
      <p>还没有评论，快来评论第一条吧</p>
    </div>
    <div v-else class="comments">
      <div v-for="comment in comments" :key="comment.id" class="comment-item">
        <div class="comment-header">
          <el-avatar :src="comment.userAvatar || defaultAvatar" :size="32" />
          <div class="comment-meta">
            <p class="comment-author">{{ comment.username }}</p>
            <span class="comment-time">{{ formatDate(comment.createdAt) }}</span>
          </div>
        </div>
        <div class="comment-content">
          {{ comment.content }}
        </div>
        <div class="comment-actions">
          <a href="#" class="action-link">回复</a>
          <a 
            v-if="canDelete(comment.userId)" 
            href="#" 
            class="action-link danger"
            @click.prevent="handleDelete(comment.id)"
          >
            删除
          </a>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useUserStore } from '@/stores/user'
import { commentApi } from '@/api'
import dayjs from 'dayjs'
import { ElMessage, ElMessageBox } from 'element-plus'

const props = defineProps({
  comments: {
    type: Array,
    default: () => []
  }
})

const emit = defineEmits(['delete'])

const userStore = useUserStore()
const defaultAvatar = 'https://via.placeholder.com/32'

const formatDate = (date) => {
  return dayjs(date).format('YYYY-MM-DD HH:mm')
}

const canDelete = (commentUserId) => {
  return userStore.isLoggedIn() && userStore.user?.id === commentUserId
}

const handleDelete = (commentId) => {
  ElMessageBox.confirm('确定要删除此评论吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const res = await commentApi.delete(commentId)
      if (res.code === 200) {
        ElMessage.success('删除成功')
        emit('delete', commentId)
      } else {
        ElMessage.error(res.message)
      }
    } catch (error) {
      ElMessage.error('删除失败')
    }
  }).catch(() => {})
}
</script>

<style scoped lang="less">
.comment-list {
  .empty-comments {
    text-align: center;
    padding: 40px 20px;
    color: var(--text-light);

    p {
      font-size: 14px;
    }
  }

  .comments {
    display: flex;
    flex-direction: column;
    gap: 20px;

    .comment-item {
      padding: 16px;
      background: var(--light-color);
      border-radius: 6px;
      transition: all 0.3s;

      &:hover {
        background: rgba(59, 130, 246, 0.05);
      }

      .comment-header {
        display: flex;
        align-items: center;
        gap: 12px;
        margin-bottom: 12px;

        .comment-meta {
          flex: 1;

          .comment-author {
            margin: 0;
            font-weight: 600;
            color: var(--dark-color);
            font-size: 14px;
          }

          .comment-time {
            font-size: 12px;
            color: var(--text-light);
          }
        }
      }

      .comment-content {
        margin-bottom: 12px;
        font-size: 14px;
        color: var(--text-color);
        line-height: 1.6;
        word-break: break-word;
      }

      .comment-actions {
        display: flex;
        gap: 12px;
        font-size: 12px;

        .action-link {
          color: var(--primary-color);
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
}
</style>
