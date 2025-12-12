package com.example.chatgpt.web;

import com.example.chatgpt.domain.Moon;
import com.example.chatgpt.domain.Planet;
import com.example.chatgpt.service.PlanetService;
import com.example.chatgpt.web.dto.MoonDto;
import com.example.chatgpt.web.dto.PlanetDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/planets")
public class PlanetController {

    private final PlanetService planetService;

    public PlanetController(PlanetService planetService) {
        this.planetService = planetService;
    }

    @GetMapping
    public List<PlanetDto> getAllPlanets() {
        return planetService.findAll().stream()
                .map(this::toPlanetDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public PlanetDto getPlanet(@PathVariable Long id) {
        return toPlanetDto(planetService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PlanetDto createPlanet(@RequestBody @Valid PlanetDto planetDto) {
        Planet created = planetService.create(fromPlanetDto(planetDto));
        return toPlanetDto(created);
    }

    @PutMapping("/{id}")
    public PlanetDto updatePlanet(@PathVariable Long id, @RequestBody @Valid PlanetDto planetDto) {
        Planet updated = planetService.update(id, fromPlanetDto(planetDto));
        return toPlanetDto(updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlanet(@PathVariable Long id) {
        planetService.delete(id);
    }

    private PlanetDto toPlanetDto(Planet planet) {
        PlanetDto dto = new PlanetDto();
        dto.setId(planet.getId());
        dto.setName(planet.getName());
        dto.setMass(planet.getMass());
        dto.setRadius(planet.getRadius());

        List<MoonDto> moons = planet.getMoons().stream()
                .map(this::toMoonDtoWithoutPlanetReference)
                .collect(Collectors.toList());
        dto.setMoons(moons);

        return dto;
    }

    private MoonDto toMoonDtoWithoutPlanetReference(Moon moon) {
        MoonDto dto = new MoonDto();
        dto.setId(moon.getId());
        dto.setName(moon.getName());
        dto.setOrbitalPeriodDays(moon.getOrbitalPeriodDays());
        // Do not set planetId here to keep nested JSON concise
        return dto;
    }

    private Planet fromPlanetDto(PlanetDto dto) {
        Planet planet = new Planet();
        planet.setName(dto.getName());
        planet.setMass(dto.getMass());
        planet.setRadius(dto.getRadius());
        return planet;
    }
}

