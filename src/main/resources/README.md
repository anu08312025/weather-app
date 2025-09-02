# Weather Application

This is a Spring Boot weather application that provides weather data through a RESTful API. The application uses Spring JPA for data persistence and is structured to follow best practices in software development.

## Features

- Fetch current weather data
- Store weather data in a database
- RESTful API for accessing weather information

## Project Structure

```
weather-app
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── weather
│   │   │               ├── WeatherApplication.java
│   │   │               ├── controller
│   │   │               │   └── WeatherController.java
│   │   │               ├── model
│   │   │               │   └── Weather.java
│   │   │               ├── repository
│   │   │               │   └── WeatherRepository.java
│   │   │               └── service
│   │   │                   └── WeatherService.java
│   │   └── resources
│   │       ├── application.properties
│   │       └── README.md
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── weather
│                       └── WeatherApplicationTests.java
├── pom.xml
└── README.md
```

## Getting Started

1. Clone the repository:
   ```
   git clone <repository-url>
   ```

2. Navigate to the project directory:
   ```
   cd weather-app
   ```

3. Build the project using Maven:
   ```
   mvn clean install
   ```

4. Run the application:
   ```
   mvn spring-boot:run
   ```

5. Access the API at `http://localhost:8080/weather`.

## Dependencies

- Spring Boot
- Spring JPA
- H2 Database (or any other database of your choice)

## License

This project is licensed under the MIT License.