<template>
  <p class="subtitle">Просмотр информации о владельцах и их добавление</p>
  <div>
    <div class="toolbar">
      <input v-model="form.surname" class="input" placeholder="Фамилия" />
      <input v-model="form.firstName" class="input" placeholder="Имя" />
      <input v-model="form.middle" class="input" placeholder="Отчество" />
      <input v-model="form.phoneNumber" class="input" placeholder="Телефон" />
      <button class="btn-primary" @click="add">
        <PlusIcon :size="18" /> Добавить владельца
      </button>
    </div>

    <table class="data-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>ФИО</th>
          <th>Телефон</th>
          <th class="right">Действия</th>
        </tr>
      </thead>
      <tbody>
        <tr v-if="store.loading.owners">
          <td colspan="4" class="status-msg">Загрузка...</td>
        </tr>
        <tr v-else-if="store.errors.owners">
          <td colspan="4" class="error-msg">Ошибка: {{ store.errors.owners }}</td>
        </tr>
        <tr v-else-if="store.owners.length === 0">
          <td colspan="4" class="status-msg">Нет данных — добавьте первого владельца</td>
        </tr>
        <tr v-for="owner in store.owners" :key="owner.idOwner">
          <td>{{ owner.idOwner }}</td>
          <td>{{ owner.surname }} {{ owner.firstName }} {{ owner.middle }}</td>
          <td>{{ owner.phoneNumber }}</td>
          <td class="right">
            <button class="btn-sm btn-danger" @click="remove(owner.idOwner)">
              <TrashIcon :size="16" />
            </button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { Plus as PlusIcon, Trash2 as TrashIcon } from 'lucide-vue-next'
import { store, reload } from '../store'
import { addOwner, deleteOwner } from '../api'

const form = reactive({ surname: '', firstName: '', middle: '', phoneNumber: '' })

async function add() {
  if (!form.surname.trim() || !form.firstName.trim()) return
  try {
    await addOwner({ ...form })
    Object.assign(form, { surname: '', firstName: '', middle: '', phoneNumber: '' })
    await reload('owners')
  } catch (e) {
    alert('Не удалось добавить: ' + e.message)
  }
}

async function remove(id) {
  if (!confirm('Удалить владельца?')) return
  try {
    await deleteOwner(id)
    await reload('owners')
  } catch (e) {
    alert('Не удалось удалить: ' + e.message)
  }
}
</script>
