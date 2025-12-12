package com.example.chatgpt.service;

import com.example.chatgpt.domain.Planet;
import com.example.chatgpt.repository.PlanetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanetService {

    private final PlanetRepository planetRepository;

    public PlanetService(PlanetRepository planetRepository) {
        this.planetRepository = planetRepository;
    }

    public List<Planet> findAll() {
        return planetRepository.findAll();
    }

    public Planet findById(Long id) {
        return planetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Planet not found with id: " + id));
    }

    public Planet create(Planet planet) {
        return planetRepository.save(planet);
    }

    public Planet update(Long id, Planet updated) {
        Planet existing = findById(id);
        existing.setName(updated.getName());
        existing.setMass(updated.getMass());
        existing.setRadius(updated.getRadius());
        return planetRepository.save(existing);
    }

    public void delete(Long id) {
        if (!planetRepository.existsById(id)) {
            throw new ResourceNotFoundException("Planet not found with id: " + id);
        }
        planetRepository.deleteById(id);
    }
}


