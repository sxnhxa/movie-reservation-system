package com.team8.movie.repository

import com.team8.movie.domain.Movie

interface MovieRepository {
    fun save(movie: Movie)
    fun findAll(): List<Movie>
}
