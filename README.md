# Toyota Connected Services Platform

RESTful API for Toyota Connected Services remote assistance operations. The solution follows Domain-Driven Design with the `subscriptions`, `assistance`, and `shared` bounded contexts.

## Features

- `POST /api/v1/vehicle-subscriptions` creates a vehicle subscription.
- `POST /api/v1/assistance-requests` creates a remote assistance request.
- Swagger UI is available at `/swagger-ui.html`.
- MySQL persistence uses the `toyota_connected_services` schema.
- Audit fields `createdAt` and `updatedAt` are populated automatically and are not exposed in responses.
- Error and validation messages support English and Spanish through `Accept-Language`.

## Running

1. Create or enable a local MySQL server.
2. Update `src/main/resources/application.properties` with your MySQL username and password.
3. Run:

```bash
./mvnw spring-boot:run
```

The application creates or updates the required tables and seeds the initial vehicle subscriptions when it starts.

## Author

Sebastian
