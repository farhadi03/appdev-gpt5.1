package com.example.chatgpt.repository;

import com.example.chatgpt.domain.Moon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MoonRepository extends JpaRepository<Moon, Long> {

    List<Moon> findByPlanetId(Long planetId);
}


