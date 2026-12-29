<script setup>
import { ref, onMounted } from 'vue'

const API_URL = 'http://localhost:8080/api'

const categories = ref([])
const product = ref({ name: '', description: '', price: null, categoryId: null })
const message = ref('')

onMounted(async () => {
  const response = await fetch(`${API_URL}/categories`)
  categories.value = await response.json()
})

async function createProduct() {
  message.value = ''

  const response = await fetch(`${API_URL}/products`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(product.value),
  })

  if (!response.ok) {
    message.value = "Le produit n'a pas pu être créé"
    return
  }

  const created = await response.json()
  message.value = `${created.name} a été créé dans ${created.categoryName}`
  product.value = { name: '', description: '', price: null, categoryId: null }
}
</script>

<template>
  <main>
    <h1>Nouveau produit</h1>
    <form class="form" @submit.prevent="createProduct">
      <input v-model="product.name" placeholder="Nom" required />
      <input v-model="product.description" placeholder="Description" />
      <input v-model.number="product.price" type="number" min="0" step="0.01" placeholder="Prix" required />
      <select v-model="product.categoryId" required>
        <option :value="null" disabled>Choisir une catégorie</option>
        <option v-for="category in categories" :key="category.id" :value="category.id">
          {{ category.name }}
        </option>
      </select>
      <button type="submit">Créer</button>
    </form>
    <p v-if="message">{{ message }}</p>
  </main>
</template>

<style scoped>
.form {
  display: flex;
  flex-direction: column;
  gap: 12px;
  max-width: 400px;
}
</style>
