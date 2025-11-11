package site.kroaddy.api.soccer.player.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.player.domain.PlayerDTO;
import site.kroaddy.api.soccer.player.service.PlayerService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/soccer/players")
public class PlayerController {

    private final PlayerService playerService;

    @PostMapping("")
    public Messenger save(PlayerDTO player) {
        Messenger messenger = playerService.save(player);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @PutMapping("/{id}")
    public Messenger update(PlayerDTO player) {
        Messenger messenger = playerService.update(player);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @DeleteMapping("/{id}")
    public Messenger delete(String id) {
        Messenger messenger = playerService.delete(id);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @GetMapping("/id/{id}")
    public Messenger findById(String id) {
        Messenger messenger = playerService.findById(id);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @GetMapping("/all")
    public Messenger findAll() {
        Messenger messenger = playerService.findAll();
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }
}
