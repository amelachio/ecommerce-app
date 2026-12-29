<script setup>
import { ref, onMounted } from 'vue'

const categories = ref([])

onMounted(async () => {
  const response = await fetch('http://localhost:8080/api/categories')
  categories.value = await response.json()
})
</script>

<template>
  <main>
    <h1>Catégories</h1>
    <ul>
      <li v-for="category in categories" :key="category.id">
        {{ category.name }} : {{ category.description }}
      </li>
    </ul>
  </main>
</template>
