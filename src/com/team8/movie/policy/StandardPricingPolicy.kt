package com.team8.movie.policy

import com.team8.movie.domain.Screening

class StandardPricingPolicy : PricingPolicy {
    override fun calculatePrice(originalPrice: Int, screening: Screening): Int {
        return originalPrice // 할인 없음, 원래 가격 그대로
    }
}