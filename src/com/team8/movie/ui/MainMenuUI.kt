package com.team8.movie.ui

import com.team8.movie.domain.Member
import com.team8.movie.policy.TimeDiscountPolicy
import com.team8.movie.repository.memory.MemoryMovieRepository
import com.team8.movie.repository.memory.MemoryReservationRepository
import com.team8.movie.repository.memory.MemoryScreeningRepository
import com.team8.movie.service.BookingCommandService
import com.team8.movie.service.BookingQueryService
import com.team8.movie.service.DataInitializer
import com.team8.movie.ui.ConsoleColor.BLUE
import com.team8.movie.ui.ConsoleColor.CYAN
import com.team8.movie.ui.ConsoleColor.GREEN
import com.team8.movie.ui.ConsoleColor.PURPLE
import com.team8.movie.ui.ConsoleColor.RED
import com.team8.movie.ui.ConsoleColor.RESET
import com.team8.movie.ui.ConsoleColor.YELLOW
import java.time.format.DateTimeFormatter
import java.util.Scanner

fun main() {
    // 1. 저장소 초기화
    val movieRepo = MemoryMovieRepository()
    val screeningRepo = MemoryScreeningRepository()
    val reservationRepo = MemoryReservationRepository()

    // 2. 서비스 및 정책 조립
    val discountPolicy = TimeDiscountPolicy()
    val bookingCommandService = BookingCommandService(reservationRepo, discountPolicy)
    val bookingQueryService = BookingQueryService(reservationRepo)
    val dataInitializer = DataInitializer(movieRepo, screeningRepo)

    // 3. 데이터 초기화 실행
    dataInitializer.run()

    val scanner = Scanner(System.`in`)

    // [추가] 날짜 형식을 "년-월-일 시:분" 으로 지정
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")

    // ==========================================
    // [로그인 UI]
    // ==========================================
    println("\n$BLUE========================================$RESET")
    println("$BLUE      🎬 8조 영화 예매 시스템 🎬$RESET")
    println("$BLUE========================================$RESET")

    print("👉 사용자 ID를 입력하세요 (예: user1): ")
    var userId = scanner.nextLine().trim()
    if (userId.isEmpty()) userId = "Guest"

    val currentUser = Member(userId, "사용자($userId)")
    println(">> 환영합니다, $CYAN[${currentUser.name}]$RESET 님!")

    var running = true

    while (running) {
        println("\n-------------------------------------------------------------------------")
        println("${CYAN}1.🎫예매하기  |  2.❌예매취소  |  3.📋내역조회  |  4.🔍상영검색  |  0.종료${RESET}")
        println("-------------------------------------------------------------------------")
        print("메뉴 선택 > ")

        when (scanner.nextLine().trim()) {
            "1" -> {
                // [기능 1] 전체 상영 목록 보여주고 예매하기
                println("\n$BLUE=== [현재 상영 중인 영화 목록] ===$RESET")
                val screenings = screeningRepo.findAll()

                if (screenings.isEmpty()) {
                    println(">> 😢 상영 중인 영화가 없습니다.")
                } else {
                    // 상영 ID 순서대로 정렬하여 출력
                    screenings.sortedBy { it.screeningId }.forEach { s ->
                        val remaining = s.totalSeats - s.reservedSeats

                        // [수정] 날짜를 예쁘게 변환해서 출력
                        val prettyTime = s.startTime.format(formatter)

                        println("[${s.screeningId}] ${s.movie.title} | 시간: $prettyTime | 잔여: $remaining/${s.totalSeats} | 정가: ${s.movie.price}원")
                    }

                    print("\n👉 예매할 상영 ID를 입력하세요 (예: S1): ")
                    val screeningId = scanner.nextLine().trim()
                    val selectedScreening = screeningRepo.findById(screeningId)

                    if (selectedScreening != null) {

                        // 좌석 배치도 출력
                        selectedScreening.printSeatMap()

                        print("👉 위 좌석표를 보고 원하시는 좌석을 입력하세요 (예: A1, B3): ")
                        var seatInput = scanner.nextLine().trim().uppercase()

                        if (seatInput.isEmpty()) {
                            println("$RED⚠️ 좌석 번호를 입력해주세요.$RESET")
                        } else {
                            try {
                                val reservation = bookingCommandService.createReservation(
                                    currentUser.memberId,
                                    selectedScreening,
                                    seatInput
                                )

                                println("\n$GREEN🎉 예매가 확정되었습니다!$RESET")
                                println(">> 예매번호: $YELLOW[${reservation.reservationId}]$RESET")
                                println(">> 영  화: ${reservation.screening.movie.title}")
                                println(">> 시  간: ${reservation.screening.startTime.format(formatter)}") // 여기도 예쁘게
                                println(">> 좌  석: $CYAN[${reservation.seatNumber}]$RESET")
                                println(">> 결제금액: $YELLOW${reservation.paymentPrice}원$RESET")
                            } catch (e: Exception) {
                                println("$RED❌ 예매 실패: ${e.message}$RESET")
                            }
                        }
                    } else {
                        println("$RED⚠️ 존재하지 않는 상영 ID입니다.$RESET")
                    }
                }
            }

            "2" -> {
                // [기능 2] 예매 취소
                println("\n$BLUE=== [예매 취소] ===$RESET")
                print("👉 취소할 예매번호를 입력하세요: ")
                val id = scanner.nextLine().trim()
                if (id.isNotEmpty()) {
                    bookingCommandService.cancelReservation(id)
                } else {
                    println("$RED⚠️ 예매번호를 입력해주세요.$RESET")
                }
            }

            "3" -> {
                // [기능 3] 내 예매 내역 조회
                println("\n$BLUE=== [${currentUser.name}님의 예매 내역] ===$RESET")
                val myReservations = bookingQueryService.getMyReservations(currentUser.memberId)

                if (myReservations.isEmpty()) {
                    println(">> 📭 예매 내역이 없습니다.")
                } else {
                    myReservations.forEach { r ->
                        val statusColor = if (r.status.name == "CANCELED") RED else GREEN

                        // [수정] 날짜 포맷 적용
                        val prettyTime = r.screening.startTime.format(formatter)

                        println("----------------------------------------")
                        println(" • 예매번호: $YELLOW${r.reservationId}$RESET")
                        println(" • 영  화: ${r.screening.movie.title}")
                        println(" • 시  간: $prettyTime")
                        println(" • 좌  석: $CYAN${r.seatNumber}$RESET")
                        println(" • 결제금액: ${r.paymentPrice}원")
                        println(" • 상  태: $statusColor${r.status}$RESET")
                    }
                    println("----------------------------------------")
                }
            }

            "4" -> {
                // [기능 4] 상영 일정 검색
                println("\n$BLUE=== [상영 일정 검색] ===$RESET")
                print("👉 검색할 영화 제목을 입력하세요 (예: 파묘): ")
                val keyword = scanner.nextLine().trim()

                if (keyword.isEmpty()) {
                    println("$RED⚠️ 검색어를 입력해주세요.$RESET")
                } else {
                    val searchResults = screeningRepo.findByMovieTitle(keyword)

                    if (searchResults.isEmpty()) {
                        println("$RED⚠️ '$keyword'에 대한 검색 결과가 없습니다.$RESET")
                    } else {
                        println("\n$GREEN✅ 검색 결과 (${searchResults.size}건):$RESET")
                        searchResults.sortedBy { it.startTime }.forEach { s ->
                            val remaining = s.totalSeats - s.reservedSeats

                            // [수정] 날짜 포맷 적용
                            val prettyTime = s.startTime.format(formatter)

                            println("[${s.screeningId}] ${s.movie.title} | 시간: $prettyTime | 잔여: $remaining/${s.totalSeats}")
                        }
                    }
                }
            }

            "0" -> {
                running = false
                println("$PURPLE👋 시스템을 종료합니다. 감사합니다.$RESET")
            }

            else -> println("$RED⚠️ 잘못된 입력입니다. 다시 선택해주세요.$RESET")
        }
    }
}