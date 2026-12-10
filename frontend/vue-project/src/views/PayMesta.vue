<template>
  <p class="subtitle">Просмотр статуса оплаты и общая информация</p>
  <div>
    <div class="toolbar">
      <select v-model="form.idCar" class="input">
        <option :value="null" disabled>Автомобиль</option>
        <option v-for="car in store.cars" :key="car.idCar" :value="car.idCar">
          {{ car.stamp }} ({{ car.numberCar }})
        </option>
      </select>
      <select v-model="form.idSpace" class="input">
        <option :value="null" disabled>Место</option>
        <option v-for="space in store.spaces" :key="space.idSpace" :value="space.idSpace">
          {{ space.idSpace }}
        </option>
      </select>
      <input v-model="form.parkingStart" type="datetime-local" class="input" />
      <input v-model="form.parkingEnd" type="datetime-local" class="input" />
      <button class="btn-primary" @click="add">+ Забронировать</button>
    </div>

    <table class="data-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Автомобиль</th>
          <th>Место</th>
          <th>Начало</th>
          <th>Конец</th>
          <th>Оплата</th>
          <th class="right">Действия</th>
        </tr>
      </thead>

      <tbody>
        <tr v-if="store.loading.payments">
          <td colspan="7" class="status-msg">Загрузка...</td>
        </tr>
        <tr v-else-if="store.errors.payments">
          <td colspan="7" class="error-msg">Ошибка: {{ store.errors.payments }}</td>
        </tr>
        <tr v-else-if="store.payments.length === 0">
          <td colspan="7" class="status-msg">Броней пока нет</td>
        </tr>
        <tr v-for="pay in store.payments" :key="pay.idPay">
          <td>{{ pay.idPay }}</td>
          <td>{{ carLabel(pay) }}</td>
          <td>{{ spaceLabel(pay) }}</td>
          <td>{{ fmt(pay.parkingStart) }}</td>
          <td>{{ pay.parkingEnd ? fmt(pay.parkingEnd) : 'ещё на парковке' }}</td>
          <td>
            <span :class="['badge', pay.payment === 'true' ? 'badge-paid': 'badge-unpaid']">
              {{ pay.payment === 'true' ? 'Оплачено' : 'Не оплачено' }}
            </span>
          </td>
          <td class="right">
            <button class="btn-sm btn-danger" @click="remove(pay.idPay)">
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
import { store, reload, carLabel, spaceLabel, fmt } from '../store'
import { addPayment, deletePayment } from '../api'
import { Trash2 as TrashIcon } from 'lucide-vue-next'

const form = reactive({ idCar: null, idSpace: null, parkingStart: '', parkingEnd: '' })

async function add() {
  if (!form.idCar || !form.idSpace || !form.parkingStart) {
    alert('Выберите машину, место и время начала')
    return
  }
  try {
    await addPayment({ ...form, payment: 'false' })
    Object.assign(form, { idCar: null, idSpace: null, parkingStart: '', parkingEnd: '' })
    await reload('payments')
  } catch (e) {
    alert('Не удалось создать бронь: ' + e.message)
  }
}

async function remove(id) {
  if (!confirm('Удалить бронь?')) return
  try {
    await deletePayment(id)
    await reload('payments')
  } catch (e) {
    alert('Не удалось удалить: ' + e.message)
  }
}
</script>
