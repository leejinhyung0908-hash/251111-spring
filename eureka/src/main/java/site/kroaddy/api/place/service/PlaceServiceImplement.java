package site.kroaddy.api.place.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.place.domain.PlaceDTO;
import site.kroaddy.api.place.repository.PlaceRepository;

@Service
@RequiredArgsConstructor
public class PlaceServiceImplement implements PlaceSerivce {
    private final PlaceRepository placeRepository;

    @Override
    public Messenger save(PlaceDTO place) {
        placeRepository.save(place);
        return Messenger.builder()
                .code(200)
                .message("Place saved successfully")
                .build();
    }

    @Override
    public Messenger saveAll(List<PlaceDTO> places) {
        return placeRepository.saveAll(places);
    }

    @Override
    public Messenger update(PlaceDTO place) {
        return placeRepository.update(place);
    }

    @Override
    public Messenger delete(String id) {
        return placeRepository.delete(id);
    }

    @Override
    public Messenger findById(String id) {
        return placeRepository.findById(id);
    }

    @Override
    public Messenger findAll() {
        var entities = placeRepository.findAll();
        return Messenger.builder()
                .code(200)
                .message("All places found successfully")
                .build();
    }

}
