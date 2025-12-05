<template>
  <footer class="footer">
    <div class="container">
      <div class="footer-content">
        <div class="footer-section">
          <h3>关于本站</h3>
          <p>这是一个基于 Vue 3 + Spring Boot 的个人博客系统，用于分享技术知识和生活感悟。</p>
        </div>
        <div class="footer-section">
          <h3>快速链接</h3>
          <ul>
            <li><router-link to="/">首页</router-link></li>
            <li><router-link to="/">分类</router-link></li>
            <li><router-link to="/">标签</router-link></li>
            <li><router-link to="/">关于</router-link></li>
          </ul>
        </div>
        <div class="footer-section">
          <h3>联系方式</h3>
          <ul>
            <li>邮箱: contact@example.com</li>
            <li>GitHub: <a href="#" target="_blank">My GitHub</a></li>
            <li>微博: <a href="#" target="_blank">@MyBlog</a></li>
          </ul>
        </div>
      </div>

      <div class="footer-bottom">
        <p>&copy; 2025 个人博客系统. 保留所有权利。</p>
        <p>基于 <a href="#" target="_blank">Vue 3</a> + <a href="#" target="_blank">Spring Boot</a> 构建</p>
      </div>
    </div>
  </footer>
</template>

<script setup>
</script>

<style scoped lang="less">
.footer {
  background: var(--dark-color);
  color: #d1d5db;
  padding: 40px 0 20px;
  margin-top: 60px;
  border-top: 1px solid var(--border-color);

  .footer-content {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
    gap: 40px;
    margin-bottom: 30px;

    .footer-section {
      h3 {
        color: white;
        font-size: 16px;
        margin-bottom: 15px;
        font-weight: 600;
      }

      p {
        font-size: 14px;
        line-height: 1.6;
        color: #9ca3af;
      }

      ul {
        list-style: none;

        li {
          font-size: 14px;
          margin-bottom: 10px;
          color: #9ca3af;

          a {
            color: #60a5fa;
            transition: color 0.3s;

            &:hover {
              color: white;
            }
          }
        }
      }
    }
  }

  .footer-bottom {
    border-top: 1px solid rgba(255, 255, 255, 0.1);
    padding-top: 20px;
    text-align: center;
    font-size: 12px;
    color: #6b7280;

    p {
      margin: 5px 0;

      a {
        color: #60a5fa;
        transition: color 0.3s;

        &:hover {
          color: white;
        }
      }
    }
  }
}

@media (max-width: 768px) {
  .footer {
    padding: 30px 0 15px;

    .footer-content {
      gap: 20px;
    }

    .footer-bottom {
      font-size: 11px;
    }
  }
}
</style>
