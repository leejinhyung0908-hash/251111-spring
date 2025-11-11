package site.kroaddy.api.soccer.team.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.team.domain.TeamDTO;
import site.kroaddy.api.soccer.team.repository.TeamRepository;

@Service
@RequiredArgsConstructor
public class TeamServiceImplement implements TeamService {
    private final TeamRepository teamRepository;

    @Override
    public Messenger save(TeamDTO team) {
        teamRepository.save(team);
        return Messenger.builder()
                .code(200)
                .message("Team saved successfully")
                .build();
    }

    @Override
    public Messenger saveAll(List<TeamDTO> teams) {
        return teamRepository.saveAll(teams);
    }

    @Override
    public Messenger update(TeamDTO team) {
        return teamRepository.update(team);
    }

    @Override
    public Messenger delete(String id) {
        return teamRepository.delete(id);
    }

    @Override
    public Messenger findById(String id) {
        return teamRepository.findById(id);
    }

    @Override
    public Messenger findAll() {
        teamRepository.findAll();
        return Messenger.builder()
                .code(200)
                .message("All teams found successfully")
                .build();
    }

    @Override
    public Messenger findByKeyword(String keyword) {
        System.out.println("[Team] 검색어: " + keyword);
        return Messenger.builder()
                .code(200)
                .message("Team search by keyword: " + keyword)
                .build();
    }
}
