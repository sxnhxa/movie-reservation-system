package com.team8.movie.policy

import com.team8.movie.domain.Screening

interface PricingPolicy {
    // 원래 가격과 상영 정보를 받아서 -> 할인된 최종 가격을 돌려줌
    fun calculatePrice(originalPrice: Int, screening: Screening): Int
}