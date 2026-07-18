package com.team8.movie.domain

import com.team8.movie.ui.ConsoleColor
import java.time.LocalDateTime

class Screening(
    val screeningId: String,
    val movie: Movie,
    val startTime: LocalDateTime,
    val totalSeats: Int
) {
    var reservedSeats: Int = 0
        private set

    // [추가] 이미 예약된 좌석 번호들을 저장하는 주머니 (중복 방지용 Set)
    val occupiedSeats = mutableSetOf<String>()

    val isSeatAvailable: Boolean
        get() = reservedSeats < totalSeats

    // 좌석 점유 (좌석 번호를 받아서 저장)
    fun reserveSeat(seatNumber: String) {
        if (!isSeatAvailable) throw IllegalStateException("매진된 상영입니다.")
        if (occupiedSeats.contains(seatNumber)) throw IllegalStateException("이미 예약된 좌석입니다.")

        occupiedSeats.add(seatNumber) // 주머니에 넣기
        reservedSeats++
    }

    // 좌석 반환
    fun releaseSeat(seatNumber: String) {
        if (reservedSeats > 0) {
            occupiedSeats.remove(seatNumber) // 주머니에서 빼기
            reservedSeats--
        }
    }

    // [핵심] 좌석 배치도를 그려주는 함수
    fun printSeatMap() {
        println("\n${ConsoleColor.BLUE}============== SCREEN ==============${ConsoleColor.RESET}")
        println("       1   2   3   4   5   6   7   8")

        // A열부터 E열까지 (5줄)
        val rows = listOf('A', 'B', 'C', 'D', 'E')

        for (row in rows) {
            print("  $row  |") // 행 이름 출력 (예: A |)
            for (col in 1..8) {
                val seatNum = "$row$col" // A1, A2...

                if (occupiedSeats.contains(seatNum)) {
                    // 예약된 자리는 빨간색 X
                    print("${ConsoleColor.RED} X  ${ConsoleColor.RESET}")
                } else {
                    // 빈 자리는 초록색 □
                    print("${ConsoleColor.GREEN} □  ${ConsoleColor.RESET}")
                }
            }
            println("|") // 줄바꿈
        }
        println("====================================\n")
    }
}