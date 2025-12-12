package com.example.chatgpt.web;

import com.example.chatgpt.domain.Planet;
import com.example.chatgpt.service.PlanetService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/planets")
public class PlanetController {

    private final PlanetService planetService;

    public PlanetController(PlanetService planetService) {
        this.planetService = planetService;
    }

    @GetMapping
    public List<Planet> getAllPlanets() {
        return planetService.findAll();
    }

    @GetMapping("/{id}")
    public Planet getPlanet(@PathVariable Long id) {
        return planetService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Planet createPlanet(@RequestBody Planet planet) {
        return planetService.create(planet);
    }

    @PutMapping("/{id}")
    public Planet updatePlanet(@PathVariable Long id, @RequestBody Planet planet) {
        return planetService.update(id, planet);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlanet(@PathVariable Long id) {
        planetService.delete(id);
    }
}


