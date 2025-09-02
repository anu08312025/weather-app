package com.example.weather.controller;

import com.example.weather.model.FavoriteCity;
import com.example.weather.service.FavoriteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favorites")
public class FavoriteController {

    private final FavoriteService svc;

    public FavoriteController(FavoriteService svc) {
        this.svc = svc;
    }

    @GetMapping
    public List<FavoriteCity> list() {
        return svc.list();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FavoriteCity add(@RequestParam String city) {
        return svc.add(city);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable Long id) {
        svc.remove(id);
    }
}
