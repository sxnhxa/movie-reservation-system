package com.team8.movie.service

import com.team8.movie.domain.Movie
import com.team8.movie.domain.Screening
import com.team8.movie.repository.MovieRepository
import com.team8.movie.repository.ScreeningRepository
import java.time.LocalDateTime

class DataInitializer(
    private val movieRepository: MovieRepository,
    private val screeningRepository: ScreeningRepository
) {
    fun run() {
        // 1. 영화 5개 생성
        val movies = listOf(
            Movie("M1", "범죄도시4", 109, 15000),
            Movie("M2", "인사이드아웃2", 96, 14000),
            Movie("M3", "파묘", 134, 14000),
            Movie("M4", "듄: 파트2", 166, 16000),
            Movie("M5", "쿵푸팬더4", 94, 13000)
        )
        // 영화 저장
        movies.forEach { movieRepository.save(it) }

        // 2. 상영 일정 생성 (오늘 날짜 기준)
        val now = LocalDateTime.now()

        // M1(범죄도시) 상영 3개
        screeningRepository.save(Screening("S1", movies[0], now.plusHours(1), 100))
        screeningRepository.save(Screening("S2", movies[0], now.plusHours(3), 100))
        screeningRepository.save(Screening("S3", movies[0], now.plusHours(5), 100))

        // M2(인사이드아웃) 상영 3개
        screeningRepository.save(Screening("S4", movies[1], now.plusHours(2), 80))
        screeningRepository.save(Screening("S5", movies[1], now.plusHours(4), 80))
        screeningRepository.save(Screening("S6", movies[1], now.plusHours(6), 80))

        // 나머지 상영
        screeningRepository.save(Screening("S7", movies[2], now.plusHours(2), 120))
        screeningRepository.save(Screening("S8", movies[3], now.plusHours(3), 150))

        // ==========================================
        // [테스트용] 조조 할인 테스트 데이터 (아침 9시)
        // ==========================================
        // 오늘 날짜의 아침 9시로 강제 설정
        val morningTime = LocalDateTime.now().withHour(9).withMinute(0)

        screeningRepository.save(Screening("S99", movies[0], morningTime, 100)) // 범죄도시 조조

        println(">> [시스템] 데이터 초기화 완료 (영화 ${movies.size}개, 상영일정 11개)")
        println(">> [Tip] 'S99' 상영을 예매하면 조조 할인이 적용됩니다.")
    }
}