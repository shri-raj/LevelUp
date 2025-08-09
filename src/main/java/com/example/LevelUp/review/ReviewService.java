package com.example.LevelUp.review;

import com.example.LevelUp.activity.ActivityService;
import com.example.LevelUp.activity.ActivityType;
import com.example.LevelUp.common.exception.ResourceNotFoundException;
import com.example.LevelUp.game.Game;
import com.example.LevelUp.game.GameService;
import com.example.LevelUp.user.User;
import com.example.LevelUp.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserService userService;
    private final GameService gameService;
    private final ActivityService activityService; // Injected ActivityService

    public ReviewDto createReview(Long gameId, Long userId, ReviewDto reviewDto) {
        User user = userService.findUserById(userId);
        Game game = gameService.findGameEntityById(gameId);

        Review review = Review.builder()
                .user(user)
                .game(game)
                .rating(reviewDto.getRating())
                .text(reviewDto.getText())
                .createdAt(LocalDateTime.now())
                .build();

        review = reviewRepository.save(review);

        // ** Create an activity for this event **
        activityService.createActivity(
                user,
                ActivityType.NEW_REVIEW,
                review.getId(),
                "wrote a review for " + game.getTitle()
        );

        return toDto(review);
    }

    // ... (other methods are unchanged) ...
    public List<ReviewDto> getReviewsForGame(Long gameId) {
        gameService.findGameEntityById(gameId); // Ensure game exists
        return reviewRepository.findByGameId(gameId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public AverageRatingDto getAverageRatingForGame(Long gameId) {
        gameService.findGameEntityById(gameId); // Ensure game exists
        AverageRatingDto avgRating = reviewRepository.findAverageRatingByGameId(gameId);
        return avgRating != null ? avgRating : new AverageRatingDto(gameId, 0.0, 0);
    }

    public void deleteReview(Long reviewId, Long currentUserId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review", "id", reviewId));

        if (!review.getUser().getId().equals(currentUserId)) {
            throw new org.springframework.security.access.AccessDeniedException("You are not authorized to delete this review");
        }

        reviewRepository.delete(review);
    }

    private ReviewDto toDto(Review review) {
        return ReviewDto.builder()
                .id(review.getId())
                .userId(review.getUser().getId())
                .username(review.getUser().getUsername())
                .gameId(review.getGame().getId())
                .rating(review.getRating())
                .text(review.getText())
                .createdAt(review.getCreatedAt())
                .build();
    }
}