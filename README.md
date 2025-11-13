# 🎯 Gestor de Tareas - Backend

API REST para gestión de tareas personales con autenticación segura mediante Microsoft Entra ID OAuth2.

## 📋 Descripción

Backend de aplicación full-stack construido con **Spring Boot 3.3.2** que proporciona un servicio de gestión de tareas con autenticación OAuth2 integrada con Microsoft Entra ID. La API incluye validación de JWT, gestión de usuarios y operaciones CRUD completas para tareas.

## 🏗️ Arquitectura

```
Backend (Spring Boot)
├── Infrastructure Layer
│   ├── Config (Security, CORS)
│   └── Security (JWT, Authentication)
├── Domain Layer
│   ├── Models (Task, User)
│   └── DTOs
├── Service Layer
│   ├── TaskService
│   └── UserService
├── Repository Layer
│   ├── TaskRepository
│   └── UserRepository
└── Controller Layer
    ├── TaskController
    └── UserController
```

## 🔧 Stack Tecnológico

- **Framework**: Spring Boot 3.3.2
- **Java**: 17.0.17
- **Database**: MySQL 8.0.44
- **Authentication**: OAuth2 (Microsoft Entra ID)
- **Build Tool**: Maven
- **ORM**: Hibernate/JPA
- **Server**: Tomcat 10.1.26

## 📦 Requisitos

- Java 17+
- Maven 3.8+
- MySQL 8.0+
- Docker & Docker Compose (opcional)

## 🚀 Instalación

### Opción 1: Local (sin Docker)

```bash
# 1. Clonar repositorio
git clone <repo-url>
cd to-do-backend

# 2. Configurar variables de entorno
cp .env.example .env
# Editar .env con tus credenciales de MySQL y Entra ID

# 3. Instalar dependencias
mvn clean install

# 4. Ejecutar aplicación
mvn spring-boot:run
```

### Opción 2: Docker Compose

```bash
# 1. Navegar a la raíz del proyecto
cd ..

# 2. Levantar servicios
docker-compose up --build

# 3. La API estará disponible en http://localhost:8080
```

## ⚙️ Configuración


### application.yml

```yaml
spring:
  datasource:
    url: jdbc:mysql://${MYSQL_HOST}:3306/${MYSQL_DATABASE}?useSSL=false&serverTimezone=UTC
    username: ${MYSQL_USER}
    password: ${MYSQL_PASSWORD}
  jpa:
    hibernate:
      ddl-auto: update
  security:
    oauth2:
      resourceserver:
        jwt:
          jwk-set-uri: https://login.microsoftonline.com/${ENTRA_TENANT_ID}/discovery/v2.0/keys

cors:
  allowed-origins: ${CORS_ALLOWED_ORIGINS}

server:
  port: 8080
```

## 📚 API Endpoints

### Tareas

| Método | Endpoint | Descripción | Autenticación |
|--------|----------|-------------|----------------|
| GET | `/api/v1/tareas` | Listar todas las tareas | ✅ Requerida |
| GET | `/api/v1/tareas/{id}` | Obtener tarea por ID | ✅ Requerida |
| POST | `/api/v1/tareas` | Crear nueva tarea | ✅ Requerida |
| PUT | `/api/v1/tareas/{id}` | Actualizar tarea | ✅ Requerida |
| DELETE | `/api/v1/tareas/{id}` | Eliminar tarea | ✅ Requerida |

### Usuarios

| Método | Endpoint | Descripción | Autenticación |
|--------|----------|-------------|----------------|
| GET | `/api/v1/usuarios` | Listar usuarios | ✅ Requerida |
| GET | `/api/v1/usuarios/{id}` | Obtener usuario por ID | ✅ Requerida |

### Salud

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/actuator/health` | Estado de la aplicación |

## 📝 Ejemplos de Uso

### Crear Tarea

```bash
curl -X POST http://localhost:8080/api/v1/tareas \
  -H "Authorization: Bearer {TOKEN}" \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Revisar documentación",
    "descripcion": "Revisar la documentación del proyecto",
    "prioridad": "ALTA",
    "estado": "PENDIENTE"
  }'
```

### Obtener Tareas

```bash
curl -X GET http://localhost:8080/api/v1/tareas \
  -H "Authorization: Bearer {TOKEN}"
```

### Actualizar Tarea

```bash
curl -X PUT http://localhost:8080/api/v1/tareas/1 \
  -H "Authorization: Bearer {TOKEN}" \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Revisar documentación actualizado",
    "estado": "EN_PROGRESO"
  }'
```

## 🔒 Seguridad

- ✅ Validación JWT con Microsoft Entra ID
- ✅ CORS configurado para frontend específico
- ✅ Stateless (sin sesiones en servidor)
- ✅ Tokens con expiración (2 horas)
- ✅ Encriptación SSL/TLS en producción

## 🏃 Flujo de Autenticación

```
Cliente (Frontend)
    ↓
1. Usuario inicia sesión con Microsoft
    ↓
2. Microsoft emite JWT Token
    ↓
3. Frontend envía Token en header Authorization
    ↓
4. Backend valida JWT contra JWK Set de Microsoft
    ↓
5. Si es válido → Acceso permitido
   Si no es válido → Error 401 Unauthorized
```

## 📊 Modelo de Datos

### Tarea
```java
{
  "id": 1,
  "titulo": "Revisar documentación",
  "descripcion": "Revisar la documentación del proyecto",
  "prioridad": "ALTA",
  "estado": "PENDIENTE",
  "createdAt": "2025-11-13T00:00:00Z",
  "updatedAt": "2025-11-13T00:00:00Z"
}
```

### Estados de Tarea
- `PENDIENTE`: Tarea no iniciada
- `EN_PROGRESO`: Tarea en ejecución
- `COMPLETADA`: Tarea finalizada

### Prioridades
- `BAJA`: Prioridad baja
- `MEDIA`: Prioridad media
- `ALTA`: Prioridad alta

## 🧪 Testing

```bash
# Ejecutar tests unitarios
mvn test

# Ejecutar tests con cobertura
mvn clean test jacoco:report
```

## 🐛 Debugging

### Ver logs en tiempo real

```bash
docker-compose logs -f spring-app
```

### Conectar a MySQL directamente

```bash
docker exec -it davivenda-mysql mysql -u davivenda -pdavivenda_secure_123
```

## 📦 Build para Producción

```bash
# Compilar
mvn clean package -DskipTests

# Ver JAR generado
ls -lh target/app.jar

# Ejecutar JAR
java -jar target/app.jar
```

## 🚨 Posibles Errores

### Error: Unable to open JDBC Connection
```
Solución: Verificar que MySQL está corriendo y credenciales son correctas
docker-compose ps
```

### Error: JWT validation failed
```
Solución: Verificar que el Tenant ID es correcto en application.yml
```

### Error: CORS policy blocked request
```
Solución: Verificar CORS_ALLOWED_ORIGINS en .env
```

## 📞 Soporte

Para reportar bugs o sugerir mejoras:
- 📧 Email: santiago.rodriguez@escuelaing.edu.co
- 🐛 Issues: Crear issue en el repositorio

## 📄 Licencia

MIT License - Ver LICENSE.md para más detalles

## 👥 Autores

- **Santiago Rodriguez Sanchez** - Desarrollo y arquitectura

## 🔗 Enlaces Útiles

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Microsoft Entra ID](https://www.microsoft.com/en-us/security/business/microsoft-entra)
- [OAuth2 RFC 6749](https://tools.ietf.org/html/rfc6749)
- [JWT.io](https://jwt.io)

---

**Última actualización**: 13 de noviembre de 2025
