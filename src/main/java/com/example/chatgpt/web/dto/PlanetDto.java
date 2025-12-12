package com.example.chatgpt.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.ArrayList;
import java.util.List;

public class PlanetDto {

    private Long id;

    @NotBlank
    private String name;

    @NotNull
    @Positive
    private Double mass;

    @NotNull
    @Positive
    private Double radius;

    @Valid
    private List<MoonDto> moons = new ArrayList<>();

    public PlanetDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getMass() {
        return mass;
    }

    public void setMass(Double mass) {
        this.mass = mass;
    }

    public Double getRadius() {
        return radius;
    }

    public void setRadius(Double radius) {
        this.radius = radius;
    }

    public List<MoonDto> getMoons() {
        return moons;
    }

    public void setMoons(List<MoonDto> moons) {
        this.moons = moons;
    }
}


