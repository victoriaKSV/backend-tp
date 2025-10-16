# TPI Microservicios – Logística de contenedores (Skeleton ejecutable)

## Servicios
- **gateway** (Spring Cloud Gateway) – puerto 8088
- **catalogos** (Camiones, Depósitos) – puerto interno 8080
- **solicitudes** (Solicitudes mínimas) – puerto interno 8080
- **distancias** (Haversine/Google Directions) – puerto interno 8080
- **keycloak** (realm `tpi`) – puerto 8080
- **Postgres** para cada servicio con JPA/Hibernate

## Requisitos
- Docker Desktop/Engine + Compose
- (Opcional para desarrollo local) JDK 17 y Maven

## Cómo levantar todo
```bash
docker compose up --build
```
- Keycloak: http://localhost:8080/
  - realm: **tpi**
  - usuarios de prueba:
    - **admin/admin** (rol: admin)
    - **cliente/cliente** (rol: cliente)
    - **chofer/chofer** (rol: transportista)
- Gateway: http://localhost:8088/

## Obtener un token (curl, flujo password grant habilitado)
```bash
curl -X POST "http://localhost:8080/realms/tpi/protocol/openid-connect/token"   -H "Content-Type: application/x-www-form-urlencoded"   -d "grant_type=password&client_id=gateway&username=admin&password=admin"
```
Copia `access_token` y úsalo como `Authorization: Bearer <token>` en los requests.

## Endpoints de prueba (autenticados)
- **Catálogos**
  - GET `http://localhost:8088/catalogos/api/camiones`
  - POST `http://localhost:8088/catalogos/api/camiones` (rol admin)
- **Solicitudes**
  - POST `http://localhost:8088/solicitudes/api/solicitudes` (cliente o admin)
  - GET  `http://localhost:8088/solicitudes/api/solicitudes`
- **Distancias**
  - POST `http://localhost:8088/distancias/api/distancias` body:
    ```json
    {"origen":{"lat":-31.4167,"lon":-64.1833}, "destino":{"lat":-34.6037,"lon":-58.3816}}
    ```

## Notas
- Si definís `GOOGLE_MAPS_API_KEY` en `docker-compose.yml`, el servicio **distancias** usará Directions API; si no, calcula con Haversine.
- Seguridad: Gateway reenvía el token y los servicios validan JWT contra Keycloak.
- Esqueleto listo para extender con Tarifas, Rutas/Tramos y reglas de negocio.
