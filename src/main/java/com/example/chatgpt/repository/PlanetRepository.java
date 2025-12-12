package com.example.chatgpt.repository;

import com.example.chatgpt.domain.Planet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanetRepository extends JpaRepository<Planet, Long> {
}


