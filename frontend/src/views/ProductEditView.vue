<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const API_URL = 'http://localhost:8080/api'

const route = useRoute()
const router = useRouter()

const categories = ref([])
const product = ref({ name: '', description: '', price: null, categoryId: null })
const message = ref('')

onMounted(async () => {
  const categoriesResponse = await fetch(`${API_URL}/categories`)
  categories.value = await categoriesResponse.json()

  const productResponse = await fetch(`${API_URL}/products/${route.params.id}`)
  if (!productResponse.ok) {
    message.value = 'Produit introuvable'
    return
  }

  const found = await productResponse.json()
  product.value = {
    name: found.name,
    description: found.description,
    price: found.price,
    categoryId: found.categoryId,
  }
})

async function updateProduct() {
  message.value = ''

  const response = await fetch(`${API_URL}/products/${route.params.id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(product.value),
  })

  if (!response.ok) {
    message.value = "Le produit n'a pas pu être modifié"
    return
  }

  router.push('/products')
}
</script>

<template>
  <main>
    <h1>Modifier le produit</h1>
    <form class="form" @submit.prevent="updateProduct">
      <input v-model="product.name" placeholder="Nom" required />
      <input v-model="product.description" placeholder="Description" />
      <input v-model.number="product.price" type="number" min="0" step="0.01" placeholder="Prix" required />
      <select v-model="product.categoryId" required>
        <option :value="null" disabled>Choisir une catégorie</option>
        <option v-for="category in categories" :key="category.id" :value="category.id">
          {{ category.name }}
        </option>
      </select>
      <button type="submit">Enregistrer</button>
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
