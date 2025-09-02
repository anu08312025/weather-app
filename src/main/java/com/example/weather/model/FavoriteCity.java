package com.example.weather.model;

import jakarta.persistence.*;

@Entity
@Table(name = "favorite_cities", uniqueConstraints = @UniqueConstraint(columnNames = "name"))
public class FavoriteCity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    public FavoriteCity() {}
    public FavoriteCity(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

