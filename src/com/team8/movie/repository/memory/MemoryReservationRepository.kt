package com.team8.movie.repository.memory

import com.team8.movie.domain.Reservation
import com.team8.movie.repository.ReservationRepository

class MemoryReservationRepository : ReservationRepository {
    private val store = mutableMapOf<String, Reservation>()

    override fun save(reservation: Reservation) {
        store[reservation.reservationId] = reservation
    }

    override fun findById(id: String): Reservation? {
        return store[id]
    }

    override fun delete(id: String) {
        store.remove(id)
    }

    // 새로 추가된 기능 구현!
    override fun findAll(): List<Reservation> {
        return store.values.toList()
    }
}