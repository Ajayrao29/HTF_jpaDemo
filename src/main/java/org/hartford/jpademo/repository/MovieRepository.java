package org.hartford.jpademo.repository;

import org.hartford.jpademo.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
