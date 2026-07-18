package com.team8.movie.repository.memory

import com.team8.movie.domain.Movie
import com.team8.movie.repository.MovieRepository

class MemoryMovieRepository : MovieRepository {
    private val store = mutableMapOf<String, Movie>()

    override fun save(movie: Movie) {
        store[movie.movieId] = movie
    }

    override fun findAll(): List<Movie> {
        return store.values.toList()
    }
}
