package com.example.LevelUp.review;

import com.example.LevelUp.user.User;
import com.example.LevelUp.user.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;
    private final UserRepository userRepository;

    @PostMapping("/games/{gameId}/reviews")
    public ResponseEntity<ReviewDto> createReview(@PathVariable Long gameId,
                                                  @Valid @RequestBody ReviewDto reviewDto,
                                                  @AuthenticationPrincipal UserDetails currentUser) {
        User user = userRepository.findByUsername(currentUser.getUsername()).get();
        ReviewDto createdReview = reviewService.createReview(gameId, user.getId(), reviewDto);
        return new ResponseEntity<>(createdReview, HttpStatus.CREATED);
    }

    @GetMapping("/games/{gameId}/reviews")
    public ResponseEntity<List<ReviewDto>> getReviewsForGame(@PathVariable Long gameId) {
        return ResponseEntity.ok(reviewService.getReviewsForGame(gameId));
    }

    @GetMapping("/games/{gameId}/average-rating")
    public ResponseEntity<AverageRatingDto> getAverageRating(@PathVariable Long gameId) {
        return ResponseEntity.ok(reviewService.getAverageRatingForGame(gameId));
    }

    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long reviewId,
                                             @AuthenticationPrincipal UserDetails currentUser) {
        User user = userRepository.findByUsername(currentUser.getUsername()).get();
        reviewService.deleteReview(reviewId, user.getId());
        return ResponseEntity.noContent().build();
    }
}