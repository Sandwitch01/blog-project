<template>
  <header class="navbar">
    <div class="container navbar-content">
      <div class="navbar-brand">
        <router-link to="/" class="logo">
          <span class="logo-icon">📝</span>
          <span class="logo-text">My Blog</span>
        </router-link>
      </div>

      <nav class="navbar-menu">
        <router-link to="/" class="nav-item">首页</router-link>
        <div class="nav-item search-box">
          <el-input v-model="searchKeyword" placeholder="搜索文章..." @keyup.enter="handleSearch">
            <template #prefix>
              <el-icon><Search /></el-icon>
            </template>
          </el-input>
        </div>
      </nav>

      <div class="navbar-actions">
        <template v-if="userStore.isLoggedIn()">
          <router-link to="/article-editor" class="btn btn-primary">
            <el-icon><Edit /></el-icon>
            发布文章
          </router-link>
          <el-dropdown @command="handleCommand">
            <div class="user-menu">
              <el-avatar :src="userStore.user?.avatar" :size="32" />
              <span class="username">{{ userStore.user?.username }}</span>
              <el-icon class="arrow"><ArrowDown /></el-icon>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">个人资料</el-dropdown-item>
                <el-dropdown-item command="dashboard">仪表盘</el-dropdown-item>
                <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
        <template v-else>
          <router-link to="/login" class="btn btn-primary">登录</router-link>
          <router-link to="/register" class="btn btn-secondary">注册</router-link>
        </template>
      </div>

      <button class="mobile-toggle" @click="mobileMenuOpen = !mobileMenuOpen">
        <el-icon><Menu /></el-icon>
      </button>
    </div>

    <!-- 移动菜单 -->
    <div v-if="mobileMenuOpen" class="mobile-menu">
      <router-link to="/" class="mobile-nav-item" @click="mobileMenuOpen = false">首页</router-link>
      <template v-if="userStore.isLoggedIn()">
        <router-link to="/article-editor" class="mobile-nav-item" @click="mobileMenuOpen = false">发布文章</router-link>
        <router-link to="/dashboard" class="mobile-nav-item" @click="mobileMenuOpen = false">仪表盘</router-link>
        <router-link to="/profile" class="mobile-nav-item" @click="mobileMenuOpen = false">个人资料</router-link>
        <a href="#" class="mobile-nav-item" @click.prevent="handleLogout">退出登录</a>
      </template>
      <template v-else>
        <router-link to="/login" class="mobile-nav-item" @click="mobileMenuOpen = false">登录</router-link>
        <router-link to="/register" class="mobile-nav-item" @click="mobileMenuOpen = false">注册</router-link>
      </template>
    </div>
  </header>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'
import { Search, Edit, Menu, ArrowDown } from '@element-plus/icons-vue'

const router = useRouter()
const userStore = useUserStore()
const searchKeyword = ref('')
const mobileMenuOpen = ref(false)

const handleSearch = () => {
  if (searchKeyword.value.trim()) {
    // 搜索功能
    console.log('搜索:', searchKeyword.value)
  }
}

const handleCommand = (command) => {
  if (command === 'logout') {
    handleLogout()
  } else if (command === 'dashboard') {
    router.push('/dashboard')
  } else if (command === 'profile') {
    router.push('/profile')
  }
}

const handleLogout = () => {
  userStore.logout()
  ElMessage.success('已退出登录')
  router.push('/')
}
</script>

<style scoped lang="less">
.navbar {
  background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-dark) 100%);
  box-shadow: var(--shadow);
  position: sticky;
  top: 0;
  z-index: 100;
  color: white;

  .navbar-content {
    display: flex;
    align-items: center;
    justify-content: space-between;
    gap: 30px;
    padding: 12px 0;
  }

  .navbar-brand {
    flex-shrink: 0;

    .logo {
      display: flex;
      align-items: center;
      gap: 8px;
      font-size: 24px;
      font-weight: bold;
      color: white;
      transition: transform 0.3s;

      &:hover {
        transform: scale(1.05);
      }

      .logo-icon {
        font-size: 28px;
      }

      .logo-text {
        font-size: 20px;
        letter-spacing: 1px;
      }
    }
  }

  .navbar-menu {
    display: flex;
    align-items: center;
    gap: 30px;
    flex: 1;

    .nav-item {
      color: rgba(255, 255, 255, 0.9);
      font-size: 15px;
      font-weight: 500;
      transition: color 0.3s;

      &:hover {
        color: white;
      }

      &.router-link-active {
        color: white;
        border-bottom: 2px solid white;
        padding-bottom: 2px;
      }
    }

    .search-box {
      flex: 0.3;
      min-width: 200px;

      :deep(.el-input) {
        --el-fill-color-blank: rgba(255, 255, 255, 0.1);
        --el-border-color: rgba(255, 255, 255, 0.2);
      }

      :deep(.el-input__wrapper) {
        background-color: rgba(255, 255, 255, 0.1);
        border: 1px solid rgba(255, 255, 255, 0.2);

        &:hover {
          background-color: rgba(255, 255, 255, 0.15);
        }
      }

      :deep(.el-input__inner) {
        color: white;

        &::placeholder {
          color: rgba(255, 255, 255, 0.6);
        }
      }
    }
  }

  .navbar-actions {
    display: flex;
    align-items: center;
    gap: 15px;
    flex-shrink: 0;

    .btn {
      padding: 8px 16px;
      border-radius: 6px;
      font-size: 14px;
      font-weight: 500;
      cursor: pointer;
      transition: all 0.3s;
      border: none;
      display: inline-flex;
      align-items: center;
      gap: 6px;

      &.btn-primary {
        background: rgba(255, 255, 255, 0.2);
        color: white;
        border: 1px solid rgba(255, 255, 255, 0.3);

        &:hover {
          background: rgba(255, 255, 255, 0.3);
        }
      }

      &.btn-secondary {
        background: transparent;
        color: white;
        border: 1px solid white;

        &:hover {
          background: rgba(255, 255, 255, 0.1);
        }
      }
    }

    .user-menu {
      display: flex;
      align-items: center;
      gap: 8px;
      cursor: pointer;
      padding: 4px 8px;
      border-radius: 6px;
      transition: background 0.3s;

      &:hover {
        background: rgba(255, 255, 255, 0.1);
      }

      .username {
        color: white;
        font-size: 14px;
      }

      .arrow {
        margin-left: 4px;
        transition: transform 0.3s;
      }
    }
  }

  .mobile-toggle {
    display: none;
    background: transparent;
    border: none;
    color: white;
    font-size: 24px;
    cursor: pointer;

    @media (max-width: 768px) {
      display: block;
    }
  }

  .mobile-menu {
    display: none;
    flex-direction: column;
    background: rgba(0, 0, 0, 0.1);
    border-top: 1px solid rgba(255, 255, 255, 0.1);

    @media (max-width: 768px) {
      display: flex;
    }

    .mobile-nav-item {
      padding: 12px 20px;
      color: rgba(255, 255, 255, 0.9);
      border-bottom: 1px solid rgba(255, 255, 255, 0.1);
      transition: background 0.3s;

      &:hover {
        background: rgba(255, 255, 255, 0.1);
        color: white;
      }

      &.router-link-active {
        background: rgba(255, 255, 255, 0.15);
        color: white;
      }
    }
  }
}

@media (max-width: 768px) {
  .navbar {
    .navbar-content {
      gap: 10px;
      padding: 8px 0;
    }

    .navbar-brand {
      .logo {
        .logo-text {
          display: none;
        }
      }
    }

    .navbar-menu {
      display: none;
    }

    .navbar-actions {
      display: none;
    }
  }
}
</style>
