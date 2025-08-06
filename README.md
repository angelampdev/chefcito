
# Chefcito 🍳

Asistente de cocina inteligente que recomienda recetas, guía paso a paso y adapta según tus electrodomésticos.

## Tecnologías

- Java 21
- Spring Boot
- Arquitectura Hexagonal
- Gradle / Maven

## Endpoints iniciales

- `POST /recipes/by-ingredients`
- `GET /recipes/{id}/steps`
- `POST /recipes/adapt`
- `POST /favorites`
- `GET /favorites`

## Cómo correr el proyecto

```bash
./gradlew bootRun