<template>
  <div class="not-found">
    <div class="container">
      <div class="not-found-content">
        <div class="error-code">404</div>
        <h1>页面未找到</h1>
        <p>抱歉，您访问的页面不存在</p>
        <router-link to="/" class="back-home-btn">返回首页</router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
</script>

<style scoped lang="less">
.not-found {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: calc(100vh - 200px);
  background: linear-gradient(135deg, var(--primary-light) 0%, var(--primary-color) 100%);

  .not-found-content {
    text-align: center;
    color: white;

    .error-code {
      font-size: 120px;
      font-weight: 700;
      line-height: 1;
      text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.2);
      animation: bounce 2s infinite;
    }

    h1 {
      font-size: 48px;
      margin: 20px 0;
      font-weight: 700;
    }

    p {
      font-size: 18px;
      margin-bottom: 40px;
      opacity: 0.9;
    }

    .back-home-btn {
      display: inline-block;
      padding: 12px 36px;
      background: white;
      color: var(--primary-color);
      font-weight: 600;
      border-radius: 8px;
      transition: all 0.3s;

      &:hover {
        transform: translateY(-2px);
        box-shadow: 0 10px 20px rgba(0, 0, 0, 0.15);
      }
    }
  }
}

@keyframes bounce {
  0%, 100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-20px);
  }
}
</style>
