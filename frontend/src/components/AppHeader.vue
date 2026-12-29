<script setup>
import { RouterLink } from 'vue-router'
</script>

<template>
  <header class="header">
    <strong>Portail marchand</strong>
    <nav>
      <RouterLink to="/">Accueil</RouterLink>
      <RouterLink to="/categories">Catégories</RouterLink>
      <RouterLink to="/products">Produits</RouterLink>
      <RouterLink to="/products/new">Nouveau produit</RouterLink>
    </nav>
  </header>
</template>

<style scoped>
.header {
  display: flex;
  justify-content: space-between;
  padding: 16px 24px;
  background: #1f2937;
  color: white;
}

nav {
  display: flex;
  gap: 16px;
}

a {
  color: white;
  text-decoration: none;
}

a.router-link-exact-active {
  text-decoration: underline;
}
</style>
