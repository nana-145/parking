<template>
  <button :class="['btn-sm', kind]" :title="title" @click="$emit('click')">
    <slot />
  </button>
</template>

<script setup>
defineProps({
  kind: { type: String, default: 'btn-primary' }, // btn-primary / btn-danger
  title: { type: String, default: '' },
})
defineEmits(['click'])
</script>
