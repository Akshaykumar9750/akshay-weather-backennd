#  Weather API Backend

A professional Weather Forecast REST API built using **Spring Boot**. 
The application fetches real-time weather and forecast data from WeatherAPI and exposes REST endpoints for frontend applications.

---

##  Live Demo

### Backend URL

[https://akshay-weather-backennd.onrender.com](https://akshay-weather-frontend.vercel.app/)

##  Tech Stack

- Java 21
- Spring Boot
- Maven
- REST API
- Docker
- Render
- Git
- GitHub


##  Project Structure

src
│
├── controller
├── service
├── client
├── dto
├── model
├── exception
├── config
└── WeatherApiApplication.java

##  API Endpoints

### Get Current Weather

GET /weather?city=Delhi

### Get Weather Forecast

GET /weather/forecast?city=Delhi&days=3



##  Architecture

Client
   │
   ▼
Controller
   │
   ▼
Service
   │
   ▼
Weather Client
   │
   ▼
WeatherAPI


##  Docker

Build Image

```bash
docker build -t weather-api .

Run Container

```bash
docker run -p 8080:8080 weather-api


##  Deployment

Backend is deployed on **Render** using Docker.


##  Features

- Current Weather
- Weather Forecast
- REST API
- Exception Handling
- Layered Architecture
- Dockerized Application
- Cloud Deployment

---

##  Future Enhancements

- Swagger Documentation
- JWT Authentication
- Redis Cache
- Logging
- Unit Testing
- CI/CD Pipeline


##  Developer

**Akshay Kumar**

