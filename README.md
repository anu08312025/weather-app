# Weather Application

This is a Spring Boot weather application that provides weather data through a RESTful API. The application uses Spring JPA for data persistence and is structured to separate concerns across different layers.

## Features

- Fetch current weather data
- RESTful API for weather information
- Integration with external weather data sources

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

### Prerequisites

- Java 11 or higher
- Maven

### Installation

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

### Running the Application

To run the application, use the following command:
```
mvn spring-boot:run
```

### API Endpoints

- `GET /weather`: Fetches current weather data.

## License

This project is licensed under the MIT License.