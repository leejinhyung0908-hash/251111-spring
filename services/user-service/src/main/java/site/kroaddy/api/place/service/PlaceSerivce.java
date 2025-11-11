package site.kroaddy.api.place.service;

import java.util.List;

import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.place.domain.PlaceDTO;

public interface PlaceSerivce {
    Messenger save(PlaceDTO place);

    Messenger update(PlaceDTO place);

    Messenger delete(String id);

    Messenger findById(String id);

    Messenger findAll();

    Messenger saveAll(List<PlaceDTO> places);
}
