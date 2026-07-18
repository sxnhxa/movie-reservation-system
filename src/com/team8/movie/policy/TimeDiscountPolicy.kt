package com.team8.movie.policy

import com.team8.movie.domain.Screening
import com.team8.movie.ui.ConsoleColor

class TimeDiscountPolicy : PricingPolicy {
    override fun calculatePrice(originalPrice: Int, screening: Screening): Int {
        val hour = screening.startTime.hour

        return when {
            hour < 10 -> { // 아침 10시 이전 (조조)
                // 노란색으로 강조!
                println("${ConsoleColor.YELLOW}✨ [조조 할인 적용] -2000원 할인되었습니다!${ConsoleColor.RESET}")
                originalPrice - 2000
            }
            hour >= 22 -> { // 밤 10시 이후 (심야)
                println("${ConsoleColor.YELLOW}🌙 [심야 할인 적용] -3000원 할인되었습니다!${ConsoleColor.RESET}")
                originalPrice - 3000
            }
            else -> originalPrice // 정가
        }
    }
}