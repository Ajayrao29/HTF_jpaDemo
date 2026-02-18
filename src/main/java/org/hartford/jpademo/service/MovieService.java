package org.hartford.jpademo.service;

import org.hartford.jpademo.entity.Movie;
import org.hartford.jpademo.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    @Autowired
    MovieRepository movieRepository;

    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public boolean deleteById(Long id) {
        if (movieRepository.existsById(id)) {
            movieRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Movie> getAll() {
        return movieRepository.findAll();
    }

    public Movie updateMovie(Long id, Movie movie) {
        Movie m = findById(id);
        if (m == null) return null;
        m.setTitle(movie.getTitle());
        m.setDirector(movie.getDirector());
        m.setGenre(movie.getGenre());
        m.setReleaseYear(movie.getReleaseYear());
        movieRepository.save(m);
        return m;
    }

    public Movie findById(Long id) {
        return movieRepository.findById(id).orElse(null);
    }
}
