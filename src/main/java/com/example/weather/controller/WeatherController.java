package com.example.weather.controller;

import com.example.weather.model.FavoriteCity;
import com.example.weather.model.Weather;
import com.example.weather.model.WeatherReportItem;
import com.example.weather.service.FavoriteService;
import com.example.weather.service.WeatherService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class WeatherController {

    private final WeatherService weatherService;
    private final FavoriteService favoriteService;

    public WeatherController(WeatherService weatherService, FavoriteService favoriteService) {
        this.weatherService = weatherService;
        this.favoriteService = favoriteService;
    }

    // existing single-city endpoint
    @GetMapping("/weather")
    public Weather getWeather(@RequestParam String location) {
        return weatherService.fetchWeatherData(location);
    }

    // 1) Report for a list you pass in the query string (comma-separated or repeated)
    // Example: /weather/report?cities=Irving,Dallas,Austin
    @GetMapping("/weather/report")
    public List<WeatherReportItem> reportForCities(@RequestParam List<String> cities) {
        return cities.stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(city -> {
                    Weather w = weatherService.fetchWeatherData(city);
                    return new WeatherReportItem(city, w.getTemperature(), w.getHumidity(), w.getDescription());
                })
                .toList();
    }

    // 2) Report for all FAVORITE cities (from H2)
    @GetMapping("/weather/report/favorites")
    public List<WeatherReportItem> reportForFavorites() {
        List<String> cities = favoriteService.list().stream()
                .map(FavoriteCity::getName)
                .toList();
        return reportForCities(cities);
    }

    // 3) Same as above, but rendered as a tiny HTML table (nice to view in a browser)
    @GetMapping(value = "/weather/report/favorites.html", produces = MediaType.TEXT_HTML_VALUE)
    public String reportForFavoritesHtml() {
        var rows = reportForFavorites();
        StringBuilder html = new StringBuilder("""
            <!doctype html><html><head><meta charset='utf-8'><title>Weather Report</title>
            <style>body{font-family:sans-serif} table{border-collapse:collapse} th,td{border:1px solid #ccc;padding:6px 10px}</style>
            </head><body><h2>Weather Report (Favorites)</h2><table>
            <thead><tr><th>City</th><th>Temp (°C)</th><th>Humidity (%)</th><th>Description</th></tr></thead><tbody>
            """);
        for (var r : rows) {
            html.append("<tr><td>").append(r.city()).append("</td><td>")
                    .append(r.tempC()).append("</td><td>")
                    .append(r.humidity()).append("</td><td>")
                    .append(r.description()).append("</td></tr>");
        }
        html.append("</tbody></table></body></html>");
        return html.toString();
    }
}
