package com.example.LevelUp.game;

import com.example.LevelUp.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository gameRepository;

    public GameDto createGame(GameDto gameDto) {
        Game game = Game.builder()
                .title(gameDto.getTitle())
                .genre(gameDto.getGenre())
                .platform(gameDto.getPlatform())
                .releaseDate(gameDto.getReleaseDate())
                .build();
        game = gameRepository.save(game);
        return toDto(game);
    }

    public GameDto getGameById(Long id) {
        Game game = findGameEntityById(id);
        return toDto(game);
    }

    public List<GameDto> searchGames(String title, String genre, LocalDate releaseDate) {
        Specification<Game> spec = Specification.where(null);
        if (title != null && !title.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%"));
        }
        if (genre != null && !genre.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.equal(cb.lower(root.get("genre")), genre.toLowerCase()));
        }
        if (releaseDate != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("releaseDate"), releaseDate));
        }

        return gameRepository.findAll(spec).stream().map(this::toDto).toList();
    }

    public Game findGameEntityById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game", "id", id));
    }

    private GameDto toDto(Game game) {
        return GameDto.builder()
                .id(game.getId())
                .title(game.getTitle())
                .genre(game.getGenre())
                .platform(game.getPlatform())
                .releaseDate(game.getReleaseDate())
                .build();
    }
}