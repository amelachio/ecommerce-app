<script setup>
import { ref, onMounted } from 'vue'

const categories = ref([])
const name = ref('')
const description = ref('')

onMounted(async () => {
  const response = await fetch('http://localhost:8080/api/categories')
  categories.value = await response.json()
})

async function createCategory() {
  const response = await fetch('http://localhost:8080/api/categories', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name: name.value, description: description.value }),
  })

  if (!response.ok) {
    alert("La catégorie n'a pas pu être créée")
    return
  }

  categories.value.push(await response.json())
  name.value = ''
  description.value = ''
}
</script>

<template>
  <main>
    <h1>Catégories</h1>
    <form @submit.prevent="createCategory">
      <input v-model="name" placeholder="Nom" required />
      <input v-model="description" placeholder="Description" />
      <button type="submit">Ajouter</button>
    </form>
    <ul>
      <li v-for="category in categories" :key="category.id">
        {{ category.name }} : {{ category.description }}
      </li>
    </ul>
  </main>
</template>
