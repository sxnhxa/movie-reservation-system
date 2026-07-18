package com.team8.movie.domain

import java.util.UUID

class Reservation(
    val reservationId: String = UUID.randomUUID().toString().substring(0, 8),
    val memberId: String,
    val screening: Screening,
    val seatNumber: String, // <--- [추가됨] 여기가 없어서 에러가 난 겁니다!
    val paymentPrice: Int,
    var status: ReservationStatus = ReservationStatus.PENDING
) {
    fun confirm() {
        this.status = ReservationStatus.CONFIRMED
    }

    fun cancel() {
        this.status = ReservationStatus.CANCELED
    }

    override fun toString(): String {
        return "예매번호:$reservationId | 영화:${screening.movie.title} | 좌석:$seatNumber | 가격:${paymentPrice}원 | 상태:$status"
    }
}