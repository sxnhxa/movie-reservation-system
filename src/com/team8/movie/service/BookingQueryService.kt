package com.team8.movie.service

import com.team8.movie.domain.Reservation
import com.team8.movie.repository.ReservationRepository

// 역할: 오직 '조회'만 담당하는 서비스 (데이터 변경 X)
class BookingQueryService(
    private val reservationRepository: ReservationRepository
) {
    // 특정 회원의 모든 예매 내역 조회
    fun getMyReservations(memberId: String): List<Reservation> {
        // Repository에서 모든 예매를 가져온 뒤, 내 ID와 일치하는 것만 필터링
        // (실제 DB라면 SQL로 처리하겠지만, 메모리 DB라 이렇게 합니다)
        val allReservations = reservationRepository.findAll() // 이 메서드 Repository에 추가 필요
        return allReservations.filter { it.memberId == memberId }
    }

    // 예매 상세 조회 (예매 번호로)
    fun getReservationDetail(reservationId: String): Reservation? {
        return reservationRepository.findById(reservationId)
    }
}