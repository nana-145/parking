import { reactive, computed } from 'vue'
import { fetchCars, fetchOwners, fetchPayments, fetchSpaces } from './api'

export const store = reactive({
    cars: [],
    owners: [],
    spaces: [],
    payments: [],
    loading: {
        cars: true, owners: true, spaces: true, payments: true,
    },
    errors: {
        cars: null, owners: null, spaces: null, payments: null,
    },
})

function normalize(data) {
    return Array.isArray(data) ? data : data?.data || []
}

async function load(key, fetcher) {
    try {
        store[key] = normalize(await fetcher())
    } catch (e) {
        store.errors[key] = e instanceof Error ? e.message : 'Неизвестная ошибка'
    } finally {
        store.loading[key] = false
    }
}

export async function reload(key) {
    store.loading[key] = true
    store.errors[key] = null
    const fetchers = {
        cars: fetchCars, owners: fetchOwners, spaces: fetchSpaces, payments: fetchPayments,
    }
    await load(key, fetchers[key])
}

export function loadAll() {
    return Promise.all([
        load('cars', fetchCars),
        load('owners', fetchOwners),
        load('spaces', fetchSpaces),
        load('payments', fetchPayments),
    ])
}

export const carsById = computed(() =>
    new Map(store.cars.map(c => [c.idCar, c]))
)
export const spacesById = computed(() =>
    new Map(store.spaces.map(s => [s.idSpace, s]))
)
export const ownersById = computed(() =>
    new Map(store.owners.map(o => [o.idOwner, o]))
)
export const getCarByID = (id) => carsById.value.get(id)
export const getSpaceByID = (id) => spacesById.value.get(id)
export const getOwnerByID = (id) => ownersById.value.get(id)

export const ownerFullName = (owner) =>
    owner ? `${owner.surname} ${owner.firstName} ${owner.middle ?? ''}`.trim() : '—'

export function paymentCar(pay) {
    return pay?.idCar != null ? getCarByID(pay.idCar) ?? null : null
}

export function paymentSpace(pay) {
    return pay?.idSpace != null ? getSpaceByID(pay.idSpace) ?? null : null
}

function getOwnerId(car) {
    if (!car) return null
    if (car.idOwner != null) return car.idOwner
    if (car.owner != null) {
        return typeof car.owner === 'object' ? car.owner.idOwner : car.owner
    }
    return null
}

export function paymentOwner(pay) {
    const id = getOwnerId(paymentCar(pay))
    return id != null ? getOwnerByID(id) ?? null : null
}

export function carOwnerLabel(car) {
    const id = getOwnerId(car)
    return id != null ? (ownerFullName(getOwnerByID(id)) ?? '—') : '—'
}

export const carLabel = (pay) =>
    pay?.idCar != null ? String(pay.idCar) : '—'

export const spaceLabel = (pay) =>
    pay?.idSpace != null ? String(pay.idSpace) : '—'

export const ownerLabel = (pay) => {
    const o = paymentOwner(pay)
    return o ? ownerFullName(o) : '—'
}

export const phoneLabel = (pay) => paymentOwner(pay)?.phoneNumber || '—'

export const fmt = (dt) => (dt ? new Date(dt).toLocaleString('ru-RU') : '')
