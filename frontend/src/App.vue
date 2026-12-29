<script setup>
import { RouterView } from 'vue-router'
import AppHeader from './components/AppHeader.vue'
</script>

<template>
  <AppHeader />
  <div class="page">
    <RouterView />
  </div>
</template>

<style scoped>
.page {
  padding: 24px;
}
</style>
