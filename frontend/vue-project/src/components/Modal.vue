<template>
  <div v-if="open" class="modal-overlay" @click.self="$emit('close')">
    <div class="modal">
      <div class="modal-head">
        <h3>{{ title }}</h3>
        <button class="modal-close" @click="$emit('close')">×</button>
      </div>

      <div class="modal-body">
        <slot />
      </div>

      <div class="modal-actions">
        <button class="btn-sm btn-danger" @click="$emit('close')">Отмена</button>
        <button class="btn-sm btn-primary" @click="$emit('ok')">{{ okText }}</button>
      </div>
    </div>
  </div>
</template>

<script setup>
defineProps({
  open: { type: Boolean, default: false },
  title: { type: String, default: '' },
  okText: { type: String, default: 'Сохранить' },
})
defineEmits(['close', 'ok'])
</script>

<style scoped>
.modal-overlay {
  position: fixed; inset: 0; z-index: 50;
  background: rgba(0, 0, 0, 0.45);
  display: flex; align-items: center; justify-content: center;
}
.modal {
  background: #fff; border-radius: 10px;
  min-width: 320px; max-width: 480px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.25);
}
.modal-head {
  display: flex; justify-content: space-between; align-items: center;
  padding: 14px 18px; border-bottom: 1px solid #eee;
}
.modal-head h3 { margin: 0; font-size: 16px; }
.modal-close {
  border: none; background: none; font-size: 20px; cursor: pointer; line-height: 1;
}
.modal-body { padding: 16px 18px; display: grid; gap: 10px; }
.modal-actions {
  display: flex; justify-content: flex-end; gap: 8px;
  padding: 12px 18px; border-top: 1px solid #eee;
}
</style>
