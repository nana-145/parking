<template>
  <div>
    <p class="subtitle">Список броней: общая информация</p>

    <table class="data-table">
      <thead>
        <tr>
          <th>Владелец</th>
          <th>Телефон</th>
          <th>Автомобиль (номер и марка)</th>
          <th>Место</th>
          <th>Начало</th>
          <th>Конец</th>
          <th>Оплата</th>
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
    <td>{{ ownerOf(pay) }}</td>
    <td>{{ phoneOf(pay) }}</td>
    <td>{{ carOf(pay) }}</td>
    <td>{{ spaceOf(pay) }}</td>
    <td>{{ fmt(pay.parkingStart) }}</td>
    <td>{{ pay.parkingEnd ? fmt(pay.parkingEnd) : 'ещё на парковке' }}</td>
    <td>
      <span :class="['badge', pay.payment === 'true' ? 'badge-paid': 'badge-unpaid']">
              {{ pay.payment === 'true' ? 'Оплачено' : 'Не оплачено' }}
            </span>
    </td>
  </tr>
</tbody>

    </table>
  </div>
</template>

<script setup>
import { store, getCarByID, getOwnerByID, getSpaceByID, ownerFullName } from '../store'

const carOf = (pay) => {
  const car = getCarByID(pay.idCar)
  return car ? `${car.stamp}, ${car.numberCar}` : `ID ${pay.idCar}`
}
const ownerOf = (pay) => ownerFullName(getOwnerByID(getCarByID(pay.idCar)?.idOwner))
const phoneOf = (pay) => getOwnerByID(getCarByID(pay.idCar)?.idOwner)?.phoneNumber ?? '—'
const spaceOf = (pay) => getSpaceByID(pay.idSpace)?.location ?? pay.idSpace
const fmt = (iso) => iso ? new Date(iso).toLocaleString('ru-RU') : '—'
</script>


