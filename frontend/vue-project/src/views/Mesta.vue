<template>
  <p class="subtitle">Просмотр статуса мест и их добавление</p>
  <div>
    <div class="toolbar">
      <button class="btn-primary" @click="modalOpen = true">+ Добавить место</button>
    </div>

    <table class="data-table">
      <TablHead :columns="columns" />

      <tbody>
        <tr v-if="store.loading.spaces">
          <td colspan="3" class="status-msg">Загрузка...</td>
        </tr>
        <tr v-else-if="store.errors.spaces">
          <td colspan="3" class="error-msg">Ошибка: {{ store.errors.spaces }}</td>
        </tr>
        <tr v-else-if="store.spaces.length === 0">
          <td colspan="3" class="status-msg">Нет данных — добавьте первое место</td>
        </tr>
        <tr v-for="space in store.spaces" :key="space.idSpace">
          <td>{{ space.idSpace }}</td>
          <td>
            <span :class="['badge', badgeClass(space.locationStatus)]">
              {{ space.locationStatus ?? '—' }}
            </span>
          </td>
          <td class="right">
            <TableButt kind="btn-danger" title="Удалить место" @click="remove(space.idSpace)">
              <TrashIcon :size="16" />
            </TableButt>
          </td>
        </tr>
      </tbody>
    </table>

    <Modal :open="modalOpen" title="Новое место" ok-text="Добавить" @close="modalOpen = false" @ok="add">
      <select v-model="form.locationStatus" class="input">
        <option :value="null" disabled>Состояние</option>
        <option value="свободно">свободно</option>
        <option value="занято">занято</option>
        <option value="забронировано">забронировано</option>
        <option value="неисправно">неисправно</option>
        <option value="временно недоступно">временно недоступно</option>
      </select>
    </Modal>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { store, reload } from '../store'
import { addSpace, deleteSpace } from '../api'
import { Trash2 as TrashIcon } from 'lucide-vue-next'
import Modal from '../components/Modal.vue'
import TableButt from '../components/TableButt.vue'
import TablHead from '../components/TablHead.vue'

const modalOpen = ref(false)
const form = reactive({ locationStatus: null })

const columns = [
  { key: 'idSpace', title: 'ID места' },
  { key: 'locationStatus', title: 'Состояние' },
  { key: 'actions', title: 'Действия', right: true },
]

function badgeClass(status) {
  if (status === 'занято') return 'badge-unpaid'
  if (status === 'забронировано') return 'badge-unpaid1'
  if (status === 'временно недоступно') return 'badge-warn'
  if (status === 'неисправно') return 'badge-warn'
  return 'badge-paid' // свободно
}

async function add() {
  if (!form.locationStatus) {
    alert('Выберите состояние')
    return
  }
  try {
    await addSpace({ ...form })
    form.locationStatus = null
    modalOpen.value = false
    await reload('spaces')
  } catch (e) {
    alert('Не удалось добавить место: ' + e.message)
  }
}

async function remove(id) {
  if (!confirm('Удалить место?')) return
  try {
    await deleteSpace(id)
    await reload('spaces')
  } catch (e) {
    alert('Не удалось удалить: ' + e.message)
  }
}
</script>
