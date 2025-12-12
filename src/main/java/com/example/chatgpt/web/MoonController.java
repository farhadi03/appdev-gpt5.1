package com.example.chatgpt.web;

import com.example.chatgpt.domain.Moon;
import com.example.chatgpt.service.MoonService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MoonController {

    private final MoonService moonService;

    public MoonController(MoonService moonService) {
        this.moonService = moonService;
    }

    @GetMapping("/moons")
    public List<Moon> getAllMoons() {
        return moonService.findAll();
    }

    @GetMapping("/moons/{id}")
    public Moon getMoon(@PathVariable Long id) {
        return moonService.findById(id);
    }

    @GetMapping("/planets/{planetId}/moons")
    public List<Moon> getMoonsForPlanet(@PathVariable Long planetId) {
        return moonService.findByPlanetId(planetId);
    }

    @PostMapping("/planets/{planetId}/moons")
    @ResponseStatus(HttpStatus.CREATED)
    public Moon createMoonForPlanet(@PathVariable Long planetId, @RequestBody Moon moon) {
        return moonService.createForPlanet(planetId, moon);
    }

    @PutMapping("/moons/{id}")
    public Moon updateMoon(@PathVariable Long id, @RequestBody Moon moon) {
        return moonService.update(id, moon);
    }

    @DeleteMapping("/moons/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMoon(@PathVariable Long id) {
        moonService.delete(id);
    }
}


