package site.kroaddy.api.soccer.team.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.team.domain.TeamDTO;

@Repository
public class TeamRepository {

    public Messenger save(TeamDTO teamDTO) {
        return Messenger.builder()
                .code(200)
                .message("Team saved successfully")
                .build();
    }

    public Messenger saveAll(List<TeamDTO> teams) {
        return Messenger.builder()
                .code(200)
                .message("All teams saved successfully")
                .build();
    }

    public Messenger update(TeamDTO team) {
        return Messenger.builder()
                .code(200)
                .message("Team updated successfully")
                .build();
    }

    public Messenger delete(String id) {
        return Messenger.builder()
                .code(200)
                .message("Team deleted successfully")
                .build();
    }

    public Messenger findById(String id) {
        return Messenger.builder()
                .code(200)
                .message("Team found successfully")
                .build();
    }

    public Messenger findAll() {
        return Messenger.builder()
                .code(200)
                .message("All teams found successfully")
                .build();
    }
}
