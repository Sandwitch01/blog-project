<template>
  <div class="profile">
    <div class="container">
      <el-card class="profile-card">
        <template #header>
          <div class="card-header">
            <span>个人资料</span>
          </div>
        </template>

        <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
          <div class="avatar-section">
            <el-avatar :src="form.avatar || defaultAvatar" :size="100" />
            <el-form-item label="头像" prop="avatar">
              <el-input v-model="form.avatar" placeholder="输入头像 URL" />
            </el-form-item>
          </div>

          <el-form-item label="用户名" prop="username">
            <el-input v-model="form.username" disabled />
          </el-form-item>

          <el-form-item label="邮箱" prop="email">
            <el-input v-model="form.email" placeholder="输入邮箱地址" />
          </el-form-item>

          <el-form-item>
            <el-button type="primary" @click="handleUpdateProfile" :loading="loading">
              保存修改
            </el-button>
          </el-form-item>
        </el-form>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useUserStore } from '@/stores/user'
import { authApi } from '@/api'
import { ElMessage } from 'element-plus'

const userStore = useUserStore()
const formRef = ref(null)
const loading = ref(false)
const defaultAvatar = 'https://via.placeholder.com/100'

const form = ref({
  username: '',
  email: '',
  avatar: ''
})

const rules = {
  email: [
    { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
  ]
}

const handleUpdateProfile = async () => {
  if (!formRef.value) return

  await formRef.value.validate(async (valid) => {
    if (!valid) return

    loading.value = true
    try {
      const res = await authApi.updateUserInfo({
        email: form.value.email,
        avatar: form.value.avatar
      })
      if (res.code === 200) {
        userStore.user.email = form.value.email
        userStore.user.avatar = form.value.avatar
        localStorage.setItem('user', JSON.stringify(userStore.user))
        ElMessage.success('保存成功')
      } else {
        ElMessage.error(res.message)
      }
    } catch (error) {
      ElMessage.error('保存失败')
    } finally {
      loading.value = false
    }
  })
}

onMounted(() => {
  if (userStore.user) {
    form.value = {
      username: userStore.user.username,
      email: userStore.user.email || '',
      avatar: userStore.user.avatar || defaultAvatar
    }
  }
})
</script>

<style scoped lang="less">
.profile {
  padding: 40px 0;
  background: var(--light-color);
  min-height: calc(100vh - 200px);

  .profile-card {
    max-width: 500px;
    margin: 0 auto;

    :deep(.el-card__body) {
      .avatar-section {
        text-align: center;
        margin-bottom: 24px;

        .el-avatar {
          margin-bottom: 16px;
        }
      }

      .el-form-item {
        margin-bottom: 20px;
      }
    }
  }
}
</style>
