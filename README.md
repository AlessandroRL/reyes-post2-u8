# Inventario CQRS

Aplicación Spring Boot + Maven que separa explícitamente el lado de comando y el lado de consulta para gestionar productos de inventario.

## Tecnologías

- Java 17
- Spring Boot 3.4.x
- Spring Web
- Spring Data JPA
- H2 en memoria
- Bean Validation

## Estructura del proyecto

```text
com.example.inventariocqrs/
├── domain/
├── command/
├── query/
├── adapter/web/
├── infrastructure/persistence/
└── InventarioCqrsApplication.java
```

## Requisitos del taller cubiertos

- Separación clara entre command y query.
- Entidad de dominio con lógica de negocio.
- Comandos inmutables.
- Query handlers sin mutación de datos.
- Controlador con rutas separadas para lectura y escritura.
- Respuestas HTTP listas para validar en Postman.

## Cómo ejecutar

1. Abrir una terminal en la raíz del proyecto.
2. Ejecutar:

```bash
mvn spring-boot:run
```

3. La API queda disponible en `http://localhost:8080`.

## Endpoints

### Comandos

- `POST /api/inventario/productos`
- `PATCH /api/inventario/productos/{id}/stock`
- `DELETE /api/inventario/productos/{id}`

### Consultas

- `GET /api/inventario/productos`
- `GET /api/inventario/productos/{id}`

## Ejemplos para Postman

### Crear producto

`POST /api/inventario/productos`

```json
{
  "nombre": "Teclado mecánico",
  "categoria": "Periféricos",
  "precioUnitario": 149900,
  "stockInicial": 12
}
```

### Actualizar stock

`PATCH /api/inventario/productos/{id}/stock`

```json
{
  "delta": 5,
  "motivo": "compra"
}
```

### Consultar productos

`GET /api/inventario/productos?soloDisponibles=true`

## Capturas PNG

Las evidencias del taller deben guardarse en esta carpeta:

- `docs/evidencias/`

Sugerencia de nombres:

- `postman-01-creacion.png`
- `postman-02-actualizacion-stock.png`
- `postman-03-listado-productos.png`
- `postman-04-error-stock-insuficiente.png`

## Paso a paso sugerido para el taller

1. Crear el proyecto Maven.
2. Crear el dominio con `Producto`, `ProductoId` y la excepción de stock.
3. Crear los comandos y sus handlers.
4. Crear los queries y sus handlers.
5. Crear el controlador HTTP.
6. Configurar persistencia H2/JPA.
7. Probar en Postman.
8. Guardar capturas PNG en `docs/evidencias/`.
9. Hacer al menos 3 commits descriptivos.
10. Subir el repositorio a GitHub.

## Commits mínimos sugeridos

- `chore: bootstrap spring boot cqrs inventory project`
- `feat: implement cqrs domain command and query layers`
- `feat: add web adapter readme and evidence layout`

## Validación

- `mvn test`

## Notas de evaluación

- El lado de comando modifica el estado.
- El lado de consulta no escribe en la base.
- Las respuestas de error quedan normalizadas por `ApiExceptionHandler`.
