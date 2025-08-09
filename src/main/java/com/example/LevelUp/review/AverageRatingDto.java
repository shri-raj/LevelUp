package com.example.LevelUp.review;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AverageRatingDto {
    private Long gameId;
    private double averageRating;
    private long totalRatings;
}