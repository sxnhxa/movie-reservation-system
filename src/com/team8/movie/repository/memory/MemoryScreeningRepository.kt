package com.team8.movie.repository.memory

import com.team8.movie.domain.Screening
import com.team8.movie.repository.ScreeningRepository

class MemoryScreeningRepository : ScreeningRepository {
    private val store = mutableMapOf<String, Screening>()

    override fun save(screening: Screening) {
        store[screening.screeningId] = screening
    }

    override fun findAll(): List<Screening> {
        return store.values.toList()
    }

    override fun findById(id: String): Screening? {
        return store[id]
    }

    // [추가됨] 검색어(title)가 포함된 영화 찾기 (대소문자 무시)
    override fun findByMovieTitle(title: String): List<Screening> {
        return store.values.filter {
            it.movie.title.contains(title, ignoreCase = true)
        }
    }
}