package site.kroaddy.api.soccer.stadium.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.stadium.domain.StadiumDTO;

@Repository
public class StadiumRepository {

    public Messenger save(StadiumDTO stadiumDTO) {
        return Messenger.builder()
                .code(200)
                .message("Stadium saved successfully")
                .build();
    }

    public Messenger saveAll(List<StadiumDTO> stadiums) {
        return Messenger.builder()
                .code(200)
                .message("All stadiums saved successfully")
                .build();
    }

    public Messenger update(StadiumDTO stadium) {
        return Messenger.builder()
                .code(200)
                .message("Stadium updated successfully")
                .build();
    }

    public Messenger delete(String id) {
        return Messenger.builder()
                .code(200)
                .message("Stadium deleted successfully")
                .build();
    }

    public Messenger findById(String id) {
        return Messenger.builder()
                .code(200)
                .message("Stadium found successfully")
                .build();
    }

    public Messenger findAll() {
        return Messenger.builder()
                .code(200)
                .message("All stadiums found successfully")
                .build();
    }
}
