# ATAT Backend - microservicios

Backend del sistema **ATAT (Alerta Temprana de Altas Temperaturas)**: proyecto **Maven
multi-módulo** con tres servicios Spring Boot independientes.

| Módulo | Puerto | Responsabilidad | Base de datos |
|---|---|---|---|
| `api-gateway` | 8080 | Punto de entrada único. Enruta las peticiones, valida el JWT y aplica el control de roles. | — |
| `servicio-monitoreo` | 8081 | Galpones, mediciones, umbrales y eventos. | H2 en archivo `data/monitoreo` |
| `servicio-identidad` | 8082 | Usuarios, roles, login, registro, recuperación de clave y perfil. | H2 en archivo `data/identidad` |

## Compilar y ejecutar

```bash
./mvnw clean package

# 3 terminales (o 3 procesos en segundo plano)
cd servicio-monitoreo && java -jar target/servicio-monitoreo-1.0.0.jar
cd servicio-identidad && java -jar target/servicio-identidad-1.0.0.jar
cd api-gateway      && java -jar target/api-gateway-1.0.0.jar
```

Prueba:

```bash
curl http://localhost:8080/api/galpones    # 401, falta el token
```

## Autenticación y roles

- `servicio-identidad` firma un **JWT** (HS256, `com.auth0:java-jwt`) y guarda las claves con
  **BCrypt** (`spring-security-crypto`).
- `api-gateway` valida ese mismo token (`JwtValidador`) y aplica las reglas por rol:

| Regla | Rol |
|---|---|
| `GET /api/galpones`, `GET /api/mediciones`, `GET /api/eventos` | cualquier usuario autenticado |
| `POST /api/eventos` | cualquier usuario autenticado (operario) |
| `PUT /api/galpones/{id}/umbrales` | Supervisor o Administrador |
| `POST`, `PUT`, `DELETE /api/galpones` | Administrador |
| `DELETE /api/eventos/{id}` | Administrador |
| todo `/api/usuarios` | Administrador |
| `/api/auth/**` (login, registro, recuperación) | público |

Respuestas: **401** sin token válido, **403** con rol insuficiente.

## Usuarios de ejemplo

Se crean en el primer arranque de `servicio-identidad`:

| Correo | Clave | Rol |
|---|---|---|
| admin@atat.cl | Admin123! | ADMINISTRADOR |
| supervisor@atat.cl | Super123! | SUPERVISOR |
| operario@atat.cl | Oper123! | OPERARIO |
| jefatura@atat.cl | Jefa123! | JEFATURA |

## Base de datos

- H2 en **modo archivo** (`spring.datasource.url=jdbc:h2:file:./data/...`): los datos sobreviven
  al reinicio del servicio.
- Consola H2: `http://localhost:8081/h2-console` y `http://localhost:8082/h2-console`
  (JDBC URL `jdbc:h2:file:./data/monitoreo`, usuario `sa`, sin clave).
- El esquema se crea automáticamente (`spring.jpa.hibernate.ddl-auto=update`).
- Script de limpieza de la tabla de prueba retirada: `db/limpieza-datos-prueba.sql`.

## Pruebas

```bash
./mvnw test
```

## Estructura

```
atat-backend/
├── pom.xml                     Parent (packaging pom) y gestión de módulos
├── db/limpieza-datos-prueba.sql Script controlado de limpieza
├── servicio-monitoreo/         Servicio de monitoreo (8081)
│   ├── controller/             GalponController, EventoController, MedicionController
│   ├── service/                GalponService, EventoService, MedicionService,
│   │                           SimuladorLecturas, ActualizadorLecturas, DatosIniciales
│   ├── model/ repository/ dto/ Entidades, repositorios y objetos de transferencia
│   └── resources/application.properties
├── servicio-identidad/         Servicio de identidad (8082)
│   ├── controller/             AuthController, UsuarioController
│   ├── service/                AuthService, JwtService, DatosInicialesUsuarios
│   ├── model/ repository/ dto/ Usuario, Rol, CodigoRecuperacion y contratos
│   └── resources/application.properties
└── api-gateway/                Gateway (8080)
    ├── controller/             MonitoreoProxyController, IdentidadProxyController
    ├── config/                 GatewayConfig, JwtValidador
    ├── filtros/FiltroJwt       Validación del token y control de roles
    └── service/ProxyService    Reenvío de peticiones entre microservicios
```

La documentación completa del proyecto (funcionalidades de la app, API externa, APK firmado,
pruebas y pasos de ejecución) está en el README del repositorio de Android: `testAtat/README.md`.
