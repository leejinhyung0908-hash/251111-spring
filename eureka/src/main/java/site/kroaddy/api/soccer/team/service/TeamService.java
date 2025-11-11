package site.kroaddy.api.soccer.team.service;

import java.util.List;

import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.team.domain.TeamDTO;

public interface TeamService {
    Messenger save(TeamDTO team);

    Messenger update(TeamDTO team);

    Messenger delete(String id);

    Messenger findById(String id);

    Messenger findAll();

    Messenger saveAll(List<TeamDTO> teams);

    Messenger findByKeyword(String keyword);
}
