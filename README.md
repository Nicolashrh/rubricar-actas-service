# actas-service – Microservicio de actas (RubriCar / EcoReporte)

Spring Boot 3.3 · Java 17 · Spring Data JPA · H2 (archivo) o MySQL · Swagger

## Ejecutar
```
mvn spring-boot:run                                   # H2 en archivo ./data (sin instalar nada)
mvn spring-boot:run -Dspring-boot.run.profiles=mysql   # MySQL local (DB_USER / DB_PASSWORD)
```
También sirve ejecutar `ActasServiceApplication` desde el IDE. Queda en `http://localhost:8080`.

- Swagger (probar endpoints): http://localhost:8080/swagger-ui.html
- Consola de la BD: http://localhost:8080/h2-console  → JDBC URL `jdbc:h2:file:./data/actasdb`, usuario `sa`, clave vacía

## Arquitectura (capas)
```
controller/  ActaController        recibe HTTP y responde (sin lógica)
service/     ActaService           reglas de negocio (folio único, 404, id lo asigna la BD)
repository/  ActaRepository        acceso a datos (Spring Data JPA)
model/       Acta                  entidad / tabla "actas" + validaciones
exception/   ManejadorErrores      traduce excepciones a 404 / 409 / 400
```

## Endpoints (`/api/v1/actas`)
| Método | Ruta | Respuestas |
|--------|------|-----------|
| GET | `/api/v1/actas` | 200 lista |
| GET | `/api/v1/actas/{id}` | 200 / 404 |
| POST | `/api/v1/actas` | 201 / 400 datos inválidos / 409 folio repetido |
| PUT | `/api/v1/actas/{id}` | 200 / 400 / 404 / 409 |
| DELETE | `/api/v1/actas/{id}` | 204 / 404 |

## Entidad Acta
`id` (autogenerado), `folio` (único), `evaluador`, `rol`, `modalidad`, `evaluado`, `nota` (1.0–7.0), `fecha`.

## Pruebas
```
mvn test
```
- `ActaServiceTest` (8): lógica del servicio, repositorio simulado con Mockito.
- `ActaControllerTest` (6): códigos HTTP y validación con MockMvc, servicio simulado con @MockBean.
