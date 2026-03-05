
# Proyecto: Sistema de Predicción de Cancelación de Clientes (Churn Prediction API)

Este proyecto consiste en un sistema backend desarrollado en Java con Spring Boot, integrado con un microservicio de Machine Learning en Python, que permite predecir la probabilidad de cancelación (churn) de clientes.

El sistema:

- Consulta clientes almacenados en PostgreSQL.

- Envía los datos al microservicio de predicción.

- Recibe la probabilidad de churn.

- Guarda el historial de predicciones.

- Proporciona estadísticas para dashboard.


## Arquitectura



```bash
  Frontend (futuro)
         ↓
  Spring Boot API (Puerto 8080)
         ↓
  PostgreSQL
         ↓
  Microservicio ML (Python - Puerto 5000)
```


## Tecnologías utilizadas

**Backend:** Java 17, Spring Boot 3, PostgreSQL, REST API, Lombok

**Machine Learning (en desarrollo):** Python, Flask / FastAPI, Modelo de clasificación binaria (Churn)


## Estructura del proyecto


```bash
  api/
 ├── controller/
 ├── service/
 ├── domain/
 │     ├── cliente/
 │     └── prediction/
 ├── exception/
```


## Endpoints disponibles

- Clientes

```bash
  GET /api/clientes
```
Lista todos los clientes.

- Realizar predicción

```bash
  POST /api/predict
```

Body:

```bash
  </> JSON

  {
    "clienteId": 1
  }
```

- Historial de predicciones por cliente

```bash
  GET /api/predict/cliente/{clienteId}
```
- Estadísticas generales

```bash
  GET /api/predict/stats
```

## Manejo errores

El sistema implementa manejo global de excepciones con ```@RestControllerAdvice.```

Si el microservicio Python no está disponible:

```html
</>JSON

{
  "status": 503,
  "error": "Servicio de predicción no disponible"
}

```
## Objetivo del proyecto

- Aplicar arquitectura backend profesional

- Integrar microservicios

- Implementar persistencia histórica

- Simular entorno productivo

- Construir aplicación web completa basada en ML
