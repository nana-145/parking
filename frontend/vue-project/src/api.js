const BASE_URL='http://localhost:8080/parking'

async function request(path, options = {}) {
    const res = await fetch(`${BASE_URL}/${path}`, {
        headers: {'Content-Type': 'application/json' },
        ...options,
    })
    if (!res.ok) {
        const text = await res.text()
        throw new Error(`HTTP ${res.status}: ${text.substring(0,100)}`)
    }
    if (res.status === 204) return null
    const data = await res.json()
    return Array.isArray(data) ? data : (data.data || [])
}

export const fetchCars = () => request('cars')
export const fetchOwners = () => request('carowner')
export const fetchSpaces = () => request('space')
export const fetchPayments = () => request('parkingpay')

export const addCar = (car) => request('cars', {method:'POST', body: JSON.stringify(car) })
export const addOwner = (owner) => request('carowner', {method:'POST', body: JSON.stringify(owner) })
export const addSpace = (space) => request('space', {method:'POST', body: JSON.stringify(space) })
export const addPayment = (payment) => request('parkingpay', {method:'POST', body: JSON.stringify(payment) })

export const deleteCar = (id) => request(`cars/${id}`, {method:'DELETE'})
export const deleteOwner = (id) => request(`carowner/${id}`, {method:'DELETE'})
export const deleteSpace = (id) => request(`space/${id}`, {method:'DELETE'})
export const deletePayment = (id) => request(`parkingpay/${id}`, {method:'DELETE'})

