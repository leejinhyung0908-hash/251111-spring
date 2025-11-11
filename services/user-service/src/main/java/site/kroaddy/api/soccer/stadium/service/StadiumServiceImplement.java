package site.kroaddy.api.soccer.stadium.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.stadium.domain.StadiumDTO;
import site.kroaddy.api.soccer.stadium.repository.StadiumRepository;

@Service
@RequiredArgsConstructor
public class StadiumServiceImplement implements StadiumService {
    private final StadiumRepository stadiumRepository;

    @Override
    public Messenger save(StadiumDTO stadium) {
        stadiumRepository.save(stadium);
        return Messenger.builder()
                .code(200)
                .message("Stadium saved successfully")
                .build();
    }

    @Override
    public Messenger saveAll(List<StadiumDTO> stadiums) {
        return stadiumRepository.saveAll(stadiums);
    }

    @Override
    public Messenger update(StadiumDTO stadium) {
        return stadiumRepository.update(stadium);
    }

    @Override
    public Messenger delete(String id) {
        return stadiumRepository.delete(id);
    }

    @Override
    public Messenger findById(String id) {
        return stadiumRepository.findById(id);
    }

    @Override
    public Messenger findAll() {
        stadiumRepository.findAll();
        return Messenger.builder()
                .code(200)
                .message("All stadiums found successfully")
                .build();
    }

    @Override
    public Messenger findByKeyword(String keyword) {
        System.out.println("[Stadium] 검색어: " + keyword);
        return Messenger.builder()
                .code(200)
                .message("Stadium search by keyword: " + keyword)
                .build();
    }
}
