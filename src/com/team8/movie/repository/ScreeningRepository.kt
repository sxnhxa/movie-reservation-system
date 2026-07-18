package com.team8.movie.repository

import com.team8.movie.domain.Screening

interface ScreeningRepository {
    fun save(screening: Screening)
    fun findAll(): List<Screening>
    fun findById(id: String): Screening?

    // [추가됨] 영화 제목으로 검색하는 기능
    fun findByMovieTitle(title: String): List<Screening>
}