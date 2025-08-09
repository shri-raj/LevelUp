package com.example.LevelUp.game;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder
public class GameDto {
    private Long id;

    @NotBlank(message = "Title cannot be blank")
    private String title;

    private String genre;

    private String platform;

    @PastOrPresent(message = "Release date must be in the past or present")
    private LocalDate releaseDate;
}