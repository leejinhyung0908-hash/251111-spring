package site.kroaddy.api.soccer.player.service;

import java.util.List;

import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.player.domain.PlayerDTO;

public interface PlayerService {
    Messenger save(PlayerDTO player);

    Messenger update(PlayerDTO player);

    Messenger delete(String id);

    Messenger findById(String id);

    Messenger findAll();

    Messenger saveAll(List<PlayerDTO> players);

    Messenger findByKeyword(String keyword);
}
