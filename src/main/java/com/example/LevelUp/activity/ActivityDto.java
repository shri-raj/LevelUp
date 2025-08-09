package com.example.LevelUp.activity;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class ActivityDto {
    private Long id;
    private Long userId;
    private String username;
    private ActivityType type;
    private Long subjectId;
    private String subjectDescription;
    private LocalDateTime createdAt;
}