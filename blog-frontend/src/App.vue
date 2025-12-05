<template>
  <div id="app" class="app-container">
    <navbar />
    <main class="main-content">
      <router-view />
    </main>
    <footer-comp />
  </div>
</template>

<script setup>
import Navbar from '@/components/common/Navbar.vue'
import FooterComp from '@/components/common/Footer.vue'
</script>

<style scoped lang="less">
.app-container {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
}

.main-content {
  flex: 1;
  padding: 20px 0;
}
</style>
