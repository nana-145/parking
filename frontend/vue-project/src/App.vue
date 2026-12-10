<template>
  <header class="top-bar">
    <img src="/название.png" alt="Логотип парковки" class="logo">
    <br><br>
    <nav class="nav">
      <button :class="['nav-btn', { active: section === 'account' }]" @click="section = 'account'">
        <ListIcon :size="18" class="icon" /> Учёт
      </button>
      <button :class="['nav-btn', { active: section === 'booking' }]" @click="section = 'booking'">
        <CalendarDaysIcon :size="18" class="icon" /> Бронирование
      </button>
    </nav>
  </header>

  <main class="content">
    <template v-if="section === 'account'">
      <h1>Управление автостоянкой</h1>

      <div class="tabs">
        <button
          v-for="tab in tabs"
          :key="tab.id"
          :class="['tab-btn', { active: activeTab === tab.id }]"
          @click="activeTab = tab.id"
        >
          {{ tab.label }}
        </button>
      </div>

      <component :is="activeComponent" />
    </template>

    <template v-else>
      <h1>Бронирование</h1>
      <Booking />
    </template>
  </main>
</template>

<script setup>
import { ref, computed } from 'vue'
import { loadAll } from './store'
import Mesta from './views/Mesta.vue'
import Vladel from './views/Vladel.vue'
import Cars from './views/Cars.vue'
import PayMesta from './views/PayMesta.vue'
import Booking from './views/Booking.vue'
import { List as ListIcon, CalendarDays as CalendarDaysIcon } from 'lucide-vue-next'

loadAll()

const section = ref('account')
const activeTab = ref('mesta')

const tabs = [
  { id: 'mesta',    label: 'Места',      component: Mesta },
  { id: 'vladel',   label: 'Владельцы',  component: Vladel },
  { id: 'cars',     label: 'Автомобили', component: Cars },
  { id: 'payments', label: 'Оплаты',     component: PayMesta },
]

const activeComponent = computed(() =>
  tabs.find(t => t.id === activeTab.value).component
)
</script>

<style scoped>
.top-bar {
   position: relative;
  background: rgb(13,6,48);
  border-bottom: 1px solid rgb(236,230,85);
  padding: 12px 24px;
}
.logo {
  position: absolute;
  left: 50%;
  top: 50%;
  transform: translate(-50%, -50%);
  height: 44px;
  width: auto;  
}
.nav-btn {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  background: none;
  border: none;
  padding: 8px 14px;
  font-size: 15px;
  color: rgb(236,230,85);
  cursor: pointer;
  border-radius: 6px;
}
.nav-btn.active { color: rgb(161, 227, 204); font-weight: 600; }

.content { 
  max-width: 1100px; 
  margin: 0 auto; 
  padding: 20px 24px; 
}
h1 { 
  font-size: 26px; 
  margin: 16px 0; 
}
.tabs {
  display: flex;
  gap: 8px;
  border-bottom: 1px solid rgb(236,230,85);
  margin-bottom: 20px;
}
.tab-btn {
  background: none;
  border: none;
  padding: 10px 16px;
  font-size: 15px;
  color: rgb(13,6,48);
  cursor: pointer;
  border-bottom: 2px solid transparent;
}
.tab-btn.active {
  color: var(--blue);
  font-weight: 600;
  border-bottom-color: var(--blue);
}
</style>