package com.team8.movie.repository

import com.team8.movie.domain.Reservation

interface ReservationRepository {
    fun save(reservation: Reservation)
    fun findById(id: String): Reservation?
    fun delete(id: String)
    fun findAll(): List<Reservation>
}