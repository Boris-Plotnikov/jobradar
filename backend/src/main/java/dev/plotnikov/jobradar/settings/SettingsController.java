package dev.plotnikov.jobradar.settings;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/settings")
public class SettingsController {

    private final SettingsService service;

    public SettingsController(SettingsService service) {
        this.service = service;
    }

    @GetMapping
    public SettingsDto get() {
        return SettingsDto.from(service.get());
    }

    @PutMapping
    public SettingsDto update(@Valid @RequestBody SettingsDto dto) {
        return SettingsDto.from(service.update(dto));
    }

    public record DailySearch(boolean enabled) {}

    @PutMapping("/daily-search")
    public SettingsDto dailySearch(@RequestBody DailySearch body) {
        return SettingsDto.from(service.setDailySearch(body.enabled()));
    }
}
