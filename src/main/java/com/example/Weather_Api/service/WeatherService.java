package com.example.Weather_Api.service;


import com.example.Weather_Api.dto.*;
import com.example.Weather_Api.model.Forecast;
import com.example.Weather_Api.model.Forecastday;
import com.example.Weather_Api.model.Root;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {

    @Value("${weather.api.key}")  //This is use for to read value from Application properties
    private String apiKey;

    @Value("${weather.api.forecast.url}")
    private String apiForecastUrl;

    @Value("${weather.api.url}")
    private String apiUrl;

    private RestTemplate template=new RestTemplate();  //this is use other api in own application

    public String test(){
        return "Good";
    }

    public WeatherResponse getData(String city){
        String url=apiUrl+"?key="+apiKey+"&q="+city;
        Root response = template.getForObject(url, Root.class); //Root.class means ye Root class ki taraha object return krega
        WeatherResponse weatherResponse=new WeatherResponse();
        weatherResponse.setCity(response.getLocation().name);
        weatherResponse.setRegion(response.getLocation().region);
        weatherResponse.setCountry(response.getLocation().country);
        String condition=response.getCurrent().getCondition().getText();
        weatherResponse.setCondition(condition);

        //String tempreture=response.getCurrent().getCondition().;
        weatherResponse.setTemprature(response.getCurrent().getTemp_c());

        return weatherResponse;
    }

    public WeatherForeCast getForcast(String city, int days){
        WeatherForeCast weatherForeCast=new WeatherForeCast();
        WeatherResponse weatherResponse=getData(city);
        WeatherForeCast response=new WeatherForeCast();

        response.setWeatherResponse(weatherResponse);
        List<DayTemp> dayTemps = new ArrayList<>();
        String url=apiForecastUrl+"?key="+apiKey+"&q="+city+"&days="+days;
        Root apiResponse = template.getForObject(url, Root.class);
        Forecast forecast=apiResponse.getForecast();
        ArrayList<Forecastday> forecastday= forecast.getForecastday();

        for(Forecastday rs: forecastday){
            DayTemp d=new DayTemp();
            d.setDate(rs.getDate());
            d.setMinTemp(rs.getDay().mintemp_c);
            d.setMinTemp(rs.getDay().avgtemp_c);
            d.setMinTemp(rs.getDay().maxtemp_c);
            dayTemps.add(d);
        }

        response.setDayTemp(dayTemps);
        return response;

    }
}
