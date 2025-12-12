package com.example.chatgpt.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Planet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Double mass;

    private Double radius;

    @OneToMany(mappedBy = "planet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Moon> moons = new ArrayList<>();

    public Planet() {
    }

    public Planet(String name, Double mass, Double radius) {
        this.name = name;
        this.mass = mass;
        this.radius = radius;
    }

    public Long getId() {
        return id;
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

    public List<Moon> getMoons() {
        return moons;
    }

    public void addMoon(Moon moon) {
        moons.add(moon);
        moon.setPlanet(this);
    }

    public void removeMoon(Moon moon) {
        moons.remove(moon);
        moon.setPlanet(null);
    }
}


