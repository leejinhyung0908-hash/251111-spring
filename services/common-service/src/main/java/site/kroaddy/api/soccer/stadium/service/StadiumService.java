package site.kroaddy.api.soccer.stadium.service;

import java.util.List;

import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.stadium.domain.StadiumDTO;

public interface StadiumService {
    Messenger save(StadiumDTO stadium);

    Messenger update(StadiumDTO stadium);

    Messenger delete(String id);

    Messenger findById(String id);

    Messenger findAll();

    Messenger saveAll(List<StadiumDTO> stadiums);

    Messenger findByKeyword(String keyword);
}
