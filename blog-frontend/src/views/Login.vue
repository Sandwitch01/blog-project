<template>
  <div class="login-container">
    <div class="login-card">
      <h1 class="title">登录</h1>
      <p class="subtitle">欢迎回来！</p>

      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        @submit.prevent="handleLogin"
      >
        <el-form-item prop="username">
          <el-input
            v-model="form.username"
            placeholder="用户名"
            prefix-icon="User"
            clearable
          />
        </el-form-item>

        <el-form-item prop="password">
          <el-input
            v-model="form.password"
            placeholder="密码"
            type="password"
            prefix-icon="Lock"
            clearable
            @keyup.enter="handleLogin"
          />
        </el-form-item>

        <el-form-item>
          <el-button
            type="primary"
            native-type="submit"
            size="large"
            style="width: 100%"
            :loading="loading"
          >
            登 录
          </el-button>
        </el-form-item>

        <div class="form-footer">
          <p>还没有账号？ <router-link to="/register">立即注册</router-link></p>
        </div>
      </el-form>

      <div class="demo-tip">
        <el-alert title="演示账号" type="info" :closable="false">
          <template #default>
            <p>用户名: demo | 密码: demo123</p>
          </template>
        </el-alert>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { authApi } from '@/api'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()
const formRef = ref(null)
const loading = ref(false)

const form = ref({
  username: '',
  password: ''
})

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const handleLogin = async () => {
  if (!formRef.value) return

  await formRef.value.validate(async (valid) => {
    if (!valid) return

    loading.value = true
    try {
      const res = await authApi.login(form.value)
      if (res.code === 200) {
        userStore.setUser(res.data.user, res.data.token)
        ElMessage.success('登录成功')
        router.push('/dashboard')
      } else {
        ElMessage.error(res.message)
      }
    } catch (error) {
      ElMessage.error('登录失败，请重试')
    } finally {
      loading.value = false
    }
  })
}
</script>

<style scoped lang="less">
.login-container {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: calc(100vh - 200px);
  background: linear-gradient(135deg, var(--primary-light) 0%, var(--primary-color) 100%);
  padding: 20px;

  .login-card {
    width: 100%;
    max-width: 400px;
    padding: 40px;
    background: white;
    border-radius: 12px;
    box-shadow: var(--shadow-lg);

    .title {
      font-size: 28px;
      font-weight: 700;
      color: var(--dark-color);
      text-align: center;
      margin-bottom: 8px;
    }

    .subtitle {
      text-align: center;
      color: var(--text-light);
      margin-bottom: 30px;
    }

    :deep(.el-form-item) {
      margin-bottom: 20px;

      .el-input__wrapper {
        padding: 8px 12px;
        border-radius: 6px;

        .el-input__inner {
          font-size: 14px;
        }
      }
    }

    :deep(.el-button) {
      border-radius: 6px;
      font-size: 16px;
      font-weight: 600;
    }

    .form-footer {
      text-align: center;
      margin-top: 20px;

      p {
        color: var(--text-light);
        font-size: 14px;

        a {
          color: var(--primary-color);
          font-weight: 600;

          &:hover {
            text-decoration: underline;
          }
        }
      }
    }

    .demo-tip {
      margin-top: 30px;

      :deep(.el-alert) {
        padding: 12px;

        p {
          margin: 0;
          font-size: 12px;
        }
      }
    }
  }
}
</style>
