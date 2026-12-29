<script setup>
import { ref, onMounted } from 'vue'

const API_URL = 'http://localhost:8080/api'

const products = ref([])

onMounted(async () => {
  const response = await fetch(`${API_URL}/products`)
  products.value = await response.json()
})
</script>

<template>
  <main>
    <h1>Produits</h1>
    <p v-if="products.length === 0">Aucun produit à afficher</p>
    <table v-else>
      <thead>
        <tr>
          <th>Nom</th>
          <th>Description</th>
          <th>Prix</th>
          <th>Catégorie</th>
          <th></th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="product in products" :key="product.id">
          <td>{{ product.name }}</td>
          <td>{{ product.description }}</td>
          <td>{{ product.price }}</td>
          <td>{{ product.categoryName }}</td>
          <td><RouterLink :to="`/products/${product.id}/edit`">Modifier</RouterLink></td>
        </tr>
      </tbody>
    </table>
  </main>
</template>

<style scoped>
table {
  border-collapse: collapse;
}

th,
td {
  padding: 8px 16px;
  border-bottom: 1px solid #ddd;
  text-align: left;
}
</style>
