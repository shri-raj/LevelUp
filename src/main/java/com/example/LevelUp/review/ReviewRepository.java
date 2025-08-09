package com.example.LevelUp.review;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByGameId(Long gameId);
    List<Review> findByUserId(Long userId);

    @Query("SELECT new com.example.LevelUp.review.AverageRatingDto(r.game.id, AVG(r.rating), COUNT(r.id)) FROM Review r WHERE r.game.id = :gameId GROUP BY r.game.id")
    AverageRatingDto findAverageRatingByGameId(Long gameId);
}