<script setup>
import { ref, onMounted } from 'vue'

const API_URL = 'http://localhost:8080/api/categories'

const categories = ref([])
const name = ref('')
const description = ref('')
const editingId = ref(null)

async function loadCategories() {
  const response = await fetch(API_URL)
  categories.value = await response.json()
}

onMounted(loadCategories)

function startEdit(category) {
  editingId.value = category.id
  name.value = category.name
  description.value = category.description
}

function resetForm() {
  editingId.value = null
  name.value = ''
  description.value = ''
}

async function saveCategory() {
  const isEditing = editingId.value !== null

  const response = await fetch(isEditing ? `${API_URL}/${editingId.value}` : API_URL, {
    method: isEditing ? 'PUT' : 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name: name.value, description: description.value }),
  })

  if (!response.ok) {
    alert("La catégorie n'a pas pu être enregistrée")
    return
  }

  resetForm()
  await loadCategories()
}

async function deleteCategory(category) {
  if (!confirm(`Supprimer ${category.name} ?`)) return

  const response = await fetch(`${API_URL}/${category.id}`, { method: 'DELETE' })

  if (response.status === 409) {
    alert('Cette catégorie contient des produits. Supprime-les ou déplace-les avant.')
    return
  }
  if (!response.ok) {
    alert("La catégorie n'a pas pu être supprimée")
    return
  }

  if (editingId.value === category.id) resetForm()
  await loadCategories()
}

</script>

<template>
  <main>
    <h1>Catégories</h1>
    <form @submit.prevent="saveCategory">
      <input v-model="name" placeholder="Nom" required />
      <input v-model="description" placeholder="Description" />
      <button type="submit">{{ editingId === null ? 'Ajouter' : 'Enregistrer' }}</button>
      <button v-if="editingId !== null" type="button" @click="resetForm">Annuler</button>
    </form>
    <ul>
      <li v-for="category in categories" :key="category.id">
        {{ category.name }} : {{ category.description }}
        <button type="button" @click="startEdit(category)">Modifier</button>
        <button type="button" @click="deleteCategory(category)">Supprimer</button>
      </li>
    </ul>
  </main>
</template>
