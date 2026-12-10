<template>
  <p class="subtitle">Просмотр информации о машинах и их добавление</p>
  <div>
    <div class="toolbar">
      <input v-model="form.stamp" class="input" placeholder="Марка" />
      <input v-model="form.color" class="input" placeholder="Цвет" />
      <input v-model="form.numberCar" class="input" placeholder="Номер" />
      <select v-model="form.idOwner" class="input">
        <option :value="null" disabled>Владелец</option>
        <option v-for="owner in store.owners" :key="owner.idOwner" :value="owner.idOwner">
          {{ owner.surname }} {{ owner.firstName }}
        </option>
      </select>
      <button class="btn-primary" @click="add">+ Добавить машину</button>
    </div>

    <table class="data-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Марка</th>
          <th>Цвет</th>
          <th>Номер</th>
          <th>Владелец</th>
          <th class="right">Действия</th>
        </tr>
      </thead>

      <tbody>
  <tr v-if="store.loading.cars">
    <td colspan="6" class="status-msg">Загрузка...</td>
  </tr>
  <tr v-else-if="store.errors.cars">
    <td colspan="6" class="error-msg">Ошибка: {{ store.errors.cars }}</td>
  </tr>
    <tr v-else-if="store.cars.length === 0">
    <td colspan="6" class="status-msg">Нет данных — добавьте первую машину</td>
  </tr>
  <tr v-for="car in store.cars" :key="car.idCar">
    <td>{{ car.idCar }}</td>
    <td>{{ car.stamp }}</td>
    <td>{{ car.color }}</td>
    <td>{{ car.numberCar }}</td>
    <td>{{ ownerLabel(car.idOwner) }}</td>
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
import { store, reload, getOwnerByID, ownerFullName } from '../store'
import { addCar, deleteCar } from '../api'
import { Plus as PlusIcon, Trash2 as TrashIcon } from 'lucide-vue-next'

const form = reactive({ stamp: '', color: '', numberCar: '', idOwner: null })

const ownerLabel = (id) => ownerFullName(getOwnerByID(id))

async function add() {
  if (!form.stamp.trim() || !form.numberCar.trim()) return
  try {
    await addCar({ ...form })
    Object.assign(form, { stamp: '', color: '', numberCar: '', idOwner: null })
    await reload('cars')
  } catch (e) {
    alert('Не удалось добавить: ' + e.message)
  }
}

async function remove(id) {
  if (!confirm('Удалить машину?')) return
  try {
    await deleteCar(id)
    await reload('cars')
  } catch (e) {
    alert('Не удалось удалить: ' + e.message)
  }
}
</script>
