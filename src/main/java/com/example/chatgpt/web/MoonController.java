package com.example.chatgpt.web;

import com.example.chatgpt.domain.Moon;
import com.example.chatgpt.service.MoonService;
import com.example.chatgpt.web.dto.MoonDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class MoonController {

    private final MoonService moonService;

    public MoonController(MoonService moonService) {
        this.moonService = moonService;
    }

    @GetMapping("/moons")
    public List<MoonDto> getAllMoons() {
        return moonService.findAll().stream()
                .map(this::toMoonDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/moons/{id}")
    public MoonDto getMoon(@PathVariable Long id) {
        return toMoonDto(moonService.findById(id));
    }

    @GetMapping("/planets/{planetId}/moons")
    public List<MoonDto> getMoonsForPlanet(@PathVariable Long planetId) {
        return moonService.findByPlanetId(planetId).stream()
                .map(this::toMoonDto)
                .collect(Collectors.toList());
    }

    @PostMapping("/planets/{planetId}/moons")
    @ResponseStatus(HttpStatus.CREATED)
    public MoonDto createMoonForPlanet(@PathVariable Long planetId, @RequestBody @Valid MoonDto moonDto) {
        Moon created = moonService.createForPlanet(planetId, fromMoonDto(moonDto));
        return toMoonDto(created);
    }

    @PutMapping("/moons/{id}")
    public MoonDto updateMoon(@PathVariable Long id, @RequestBody @Valid MoonDto moonDto) {
        Moon updated = moonService.update(id, fromMoonDto(moonDto));
        return toMoonDto(updated);
    }

    @DeleteMapping("/moons/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMoon(@PathVariable Long id) {
        moonService.delete(id);
    }

    private MoonDto toMoonDto(Moon moon) {
        MoonDto dto = new MoonDto();
        dto.setId(moon.getId());
        dto.setName(moon.getName());
        dto.setOrbitalPeriodDays(moon.getOrbitalPeriodDays());
        if (moon.getPlanet() != null) {
            dto.setPlanetId(moon.getPlanet().getId());
        }
        return dto;
    }

    private Moon fromMoonDto(MoonDto dto) {
        Moon moon = new Moon();
        moon.setName(dto.getName());
        moon.setOrbitalPeriodDays(dto.getOrbitalPeriodDays());
        return moon;
    }
}

