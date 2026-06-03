package ru.shaBash.main.controllers.testController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/test")
public class TestController {

    @GetMapping
    public String testController() {
        log.info("Контроллер работает");
        return "Работает";
    }
}
