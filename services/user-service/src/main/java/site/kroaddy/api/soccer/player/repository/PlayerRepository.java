package site.kroaddy.api.soccer.player.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.player.domain.PlayerDTO;

@Repository
public class PlayerRepository {

    public Messenger save(PlayerDTO playerDTO) {
        return Messenger.builder()
                .code(200)
                .message("Player saved successfully")
                .build();
    }

    public Messenger saveAll(List<PlayerDTO> players) {
        return Messenger.builder()
                .code(200)
                .message("All players saved successfully")
                .build();
    }

    public Messenger update(PlayerDTO player) {
        return Messenger.builder()
                .code(200)
                .message("Player updated successfully")
                .build();
    }

    public Messenger delete(String id) {
        return Messenger.builder()
                .code(200)
                .message("Player deleted successfully")
                .build();
    }

    public Messenger findById(String id) {
        return Messenger.builder()
                .code(200)
                .message("Player found successfully")
                .build();
    }

    public Messenger findAll() {
        return Messenger.builder()
                .code(200)
                .message("All players found successfully")
                .build();
    }
}
