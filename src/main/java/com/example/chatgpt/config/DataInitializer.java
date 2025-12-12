package com.example.chatgpt.config;

import com.example.chatgpt.domain.Moon;
import com.example.chatgpt.domain.Planet;
import com.example.chatgpt.domain.User;
import com.example.chatgpt.repository.PlanetRepository;
import com.example.chatgpt.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadSamplePlanets(PlanetRepository planetRepository) {
        return args -> {
            if (planetRepository.count() > 0) {
                return;
            }

            Planet earth = new Planet("Earth", 5.972e24, 6371.0);
            Moon moon = new Moon("Moon", 27.32);
            earth.addMoon(moon);

            Planet mars = new Planet("Mars", 6.39e23, 3389.5);
            mars.addMoon(new Moon("Phobos", 0.319));
            mars.addMoon(new Moon("Deimos", 1.263));

            planetRepository.save(earth);
            planetRepository.save(mars);
        };
    }

    @Bean
    CommandLineRunner loadSampleUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() > 0) {
                return;
            }

            User admin = new User(
                    "admin",
                    passwordEncoder.encode("admin123"),
                    "ADMIN"
            );

            User user = new User(
                    "user",
                    passwordEncoder.encode("user123"),
                    "USER"
            );

            userRepository.save(admin);
            userRepository.save(user);
        };
    }
}

