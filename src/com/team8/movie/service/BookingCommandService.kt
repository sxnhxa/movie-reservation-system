package com.team8.movie.service

import com.team8.movie.domain.Reservation
import com.team8.movie.domain.Screening
import com.team8.movie.policy.PricingPolicy
import com.team8.movie.repository.ReservationRepository

class BookingCommandService(
    private val reservationRepository: ReservationRepository,
    private val pricingPolicy: PricingPolicy
) {
    fun createReservation(memberId: String, screening: Screening, seatNumber: String): Reservation {

        // 1. 좌석 확인 및 점유 (여기서 중복 체크도 함)
        screening.reserveSeat(seatNumber) // seatNumber 전달!

        // 2. 할인 적용
        val finalPrice = pricingPolicy.calculatePrice(screening.movie.price, screening)

        // 3. 예매 객체 생성
        val reservation = Reservation(
            memberId = memberId,
            screening = screening,
            seatNumber = seatNumber,
            paymentPrice = finalPrice
        )
        reservation.confirm()

        // 4. 저장
        reservationRepository.save(reservation)
        return reservation
    }

    fun cancelReservation(reservationId: String) {
        val reservation = reservationRepository.findById(reservationId)
        if (reservation != null) {
            reservation.cancel()

            // [수정] 취소할 때 해당 좌석 번호를 콕 집어서 반환
            reservation.screening.releaseSeat(reservation.seatNumber)

            println("취소 완료: ${reservation.reservationId}")
        } else {
            println("예매 정보를 찾을 수 없습니다.")
        }
    }
}