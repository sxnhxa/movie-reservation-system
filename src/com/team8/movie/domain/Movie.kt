package com.team8.movie.domain

data class Movie(
    val movieId: String,
    val title: String,
    val runningTime: Int,
    val price: Int
) {
    // ${runningTime} 처럼 중괄호를 쳐야 뒤에 '분'과 구분이 됩니다.
    override fun toString(): String = "[$title] ${runningTime}분 - ${price}원"
}