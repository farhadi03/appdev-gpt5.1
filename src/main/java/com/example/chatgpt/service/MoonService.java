package com.example.chatgpt.service;

import com.example.chatgpt.domain.Moon;
import com.example.chatgpt.domain.Planet;
import com.example.chatgpt.repository.MoonRepository;
import com.example.chatgpt.repository.PlanetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MoonService {

    private final MoonRepository moonRepository;
    private final PlanetRepository planetRepository;

    public MoonService(MoonRepository moonRepository, PlanetRepository planetRepository) {
        this.moonRepository = moonRepository;
        this.planetRepository = planetRepository;
    }

    public List<Moon> findAll() {
        return moonRepository.findAll();
    }

    public Moon findById(Long id) {
        return moonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Moon not found with id: " + id));
    }

    public List<Moon> findByPlanetId(Long planetId) {
        return moonRepository.findByPlanetId(planetId);
    }

    public Moon createForPlanet(Long planetId, Moon moon) {
        Planet planet = planetRepository.findById(planetId)
                .orElseThrow(() -> new ResourceNotFoundException("Planet not found with id: " + planetId));
        moon.setPlanet(planet);
        return moonRepository.save(moon);
    }

    public Moon update(Long id, Moon updated) {
        Moon existing = findById(id);
        existing.setName(updated.getName());
        existing.setOrbitalPeriodDays(updated.getOrbitalPeriodDays());
        return moonRepository.save(existing);
    }

    public void delete(Long id) {
        if (!moonRepository.existsById(id)) {
            throw new ResourceNotFoundException("Moon not found with id: " + id);
        }
        moonRepository.deleteById(id);
    }
}


