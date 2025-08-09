package com.example.LevelUp.activity;

import com.example.LevelUp.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "activities")
public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user; // The user who performed the action

    @Enumerated(EnumType.STRING)
    private ActivityType type;

    private Long subjectId; // e.g., reviewId, followedUserId
    private String subjectDescription; // e.g., "Review on 'Cyberpunk 2077'", "started following 'Player2'"

    private LocalDateTime createdAt;
}