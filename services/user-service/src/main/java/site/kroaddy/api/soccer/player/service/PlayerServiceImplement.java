package site.kroaddy.api.soccer.player.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.player.domain.PlayerDTO;
import site.kroaddy.api.soccer.player.repository.PlayerRepository;

@Service
@RequiredArgsConstructor
public class PlayerServiceImplement implements PlayerService {
    private final PlayerRepository playerRepository;

    @Override
    public Messenger save(PlayerDTO player) {
        playerRepository.save(player);
        return Messenger.builder()
                .code(200)
                .message("Player saved successfully")
                .build();
    }

    @Override
    public Messenger saveAll(List<PlayerDTO> players) {
        return playerRepository.saveAll(players);
    }

    @Override
    public Messenger update(PlayerDTO player) {
        return playerRepository.update(player);
    }

    @Override
    public Messenger delete(String id) {
        return playerRepository.delete(id);
    }

    @Override
    public Messenger findById(String id) {
        return playerRepository.findById(id);
    }

    @Override
    public Messenger findAll() {
        playerRepository.findAll();
        return Messenger.builder()
                .code(200)
                .message("All players found successfully")
                .build();
    }

    @Override
    public Messenger findByKeyword(String keyword) {
        System.out.println("[Player] 검색어: " + keyword);
        return Messenger.builder()
                .code(200)
                .message("Player search by keyword: " + keyword)
                .build();
    }
}
