package com.example.weather.service;

import com.example.weather.model.FavoriteCity;
import com.example.weather.repository.FavoriteCityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteCityRepository repo;

    public FavoriteServiceImpl(FavoriteCityRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<FavoriteCity> list() {
        return repo.findAll();
    }

    @Override
    public FavoriteCity add(String city) {
        return repo.findByNameIgnoreCase(city)
                .orElseGet(() -> repo.save(new FavoriteCity(city.trim())));
    }

    @Override
    public void remove(Long id) {
        repo.deleteById(id);
    }
}
