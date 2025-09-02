package com.example.weather.service;

import com.example.weather.model.FavoriteCity;
import java.util.List;

public interface FavoriteService {
    List<FavoriteCity> list();
    FavoriteCity add(String city);
    void remove(Long id);
}
