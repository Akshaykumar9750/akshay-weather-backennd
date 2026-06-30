package com.example.Weather_Api.controller;


import com.example.Weather_Api.dto.WeatherForeCast;
import com.example.Weather_Api.dto.WeatherResponse;
import com.example.Weather_Api.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@CrossOrigin(origins = "*")
public class WeatherController {

    @Autowired

    private WeatherService weatherService;


    @GetMapping("/{city}")
    public String  getWeatherData(@PathVariable String city){
        return weatherService.test();
    }

    @GetMapping("/my/{city}")
    public WeatherResponse getWeather(@PathVariable String city){
        return weatherService.getData(city);
    }

    @GetMapping("/forecast")
    public WeatherForeCast getForcast(@RequestParam String city, @RequestParam int days){
        return weatherService.getForcast(city, days);
    }

}