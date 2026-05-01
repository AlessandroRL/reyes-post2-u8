# Inventario CQRS

Aplicación Spring Boot + Maven que separa el lado de comando y el lado de consulta para gestionar productos de inventario.

## Requerimientos cubiertos

- Separación explícita entre `command` y `query`.
- Entidad de dominio con lógica de negocio.
- Comandos inmutables.
- Query handlers sin mutación de datos.
- Controlador con rutas separadas para lectura y escritura.
- Respuestas HTTP validadas en Postman.

## Endpoints

### Comandos

- `POST /api/inventario/productos`
- `PATCH /api/inventario/productos/{id}/stock`
- `DELETE /api/inventario/productos/{id}`

### Consultas

- `GET /api/inventario/productos`
- `GET /api/inventario/productos/{id}`

## Evidencias PNG

Las capturas se encuentran en [evidencias](evidencias).

### Creación de producto

![Postman - creación](evidencias/postman-01-creacion.png)

### Actualización de stock

![Postman - actualización de stock](evidencias/postman-02-actualizacion-stock.png)

### Listado de productos

![Postman - listado de productos](evidencias/postman-03-listado-productos.png)

### Error de stock insuficiente

![Postman - error stock insuficiente](evidencias/postman-04-error-stock-insuficiente.png)
