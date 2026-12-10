<template>
  <thead>
    <tr>
      <th v-for="col in columns" :key="col.key" :class="col.right ? 'right' : ''">
        {{ col.title }}
      </th>
      </tr>
  </thead>
</template>

<script setup>
defineProps({
  columns: { type: Array, required: true }, // [{ key, title, right? }]
})
</script>
