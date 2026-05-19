# Jumbo Store Locator

REST API to find the 5 nearest Jumbo stores to a given location.

## Quick Start

### Docker (recommended)
```bash
docker compose up --build
```
App runs on `http://localhost:8080`

### Local
```bash
mvn spring-boot:run
```
App runs on `http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/stores/nearest?lat={lat}&lng={lng}&limit={n}` | Find nearest stores (default limit: 5) |
| GET | `/api/v1/stores/{uuid}` | Get store by UUID |

### Example

GET /api/v1/stores/nearest?lat=52.0116&lng=4.3571&limit=5

## Interactive Map

Visit the root URL (`/`) for a Leaflet-based map UI where you can:
- Click anywhere on the map to find nearest stores
- Use "Use My Location" for browser geolocation

## API Documentation

Swagger UI available at `/swagger-ui.html`

## Tech Stack

- Java 25, Spring Boot 4
- Haversine formula for distance calculation
- springdoc-openapi for API documentation
- Leaflet.js for the interactive map
- Docker for containerization
