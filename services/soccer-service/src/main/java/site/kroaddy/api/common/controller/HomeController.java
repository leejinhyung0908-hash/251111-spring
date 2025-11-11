package site.kroaddy.api.common.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

import site.kroaddy.api.common.domain.Messenger;

@RestController
public class HomeController {
    @GetMapping("/")
    public Messenger home() {
        return Messenger.builder()
                .code(200)
                .message("API Server is running.")
                .build();
    }

    @GetMapping("/docs")
    public RedirectView docs() {
        return new RedirectView("/swagger-ui/index.html");
    }

}
