# 🔐 Auth & User Management Microservice

Microservicio profesional de autenticación y gestión de usuarios construido con **Spring Boot**, **Spring Security**, **JWT** y **PostgreSQL**.

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0-6DB33F?style=for-the-badge&logo=spring-boot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=for-the-badge&logo=postgresql)
![JWT](https://img.shields.io/badge/JWT-Security-000000?style=for-the-badge&logo=json-web-tokens)
![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?style=for-the-badge&logo=docker)

---

## 📋 Tabla de Contenidos

- [Características](#-características)
- [Tecnologías](#️-tecnologías)
- [Arquitectura](#-arquitectura)
- [Instalación](#-instalación)
- [Configuración](#️-configuración)
- [Endpoints API](#-endpoints-api)
- [Testing](#-testing)
- [Seguridad](#-seguridad)
- [Autor](#-autor)

---

## ✨ Características

### Autenticación
- ✅ Registro de usuarios con validación de datos
- ✅ Login con generación de tokens JWT
- ✅ Encriptación de contraseñas con BCrypt
- ✅ Tokens con expiración configurable (24 horas)
- ✅ Refresh token strategy ready

### Gestión de Usuarios
- ✅ CRUD completo de usuarios
- ✅ Búsqueda por ID y email
- ✅ Actualización parcial de datos
- ✅ Activación/Desactivación de cuentas
- ✅ Sistema de roles (USER, ADMIN, MODERATOR)

### Seguridad
- ✅ Control de acceso basado en roles (RBAC)
- ✅ Endpoints protegidos con JWT
- ✅ Validación de permisos en tiempo real
- ✅ Manejo centralizado de excepciones
- ✅ CORS configurado para desarrollo y producción

### Calidad de Código
- ✅ Arquitectura en capas (Controller → Service → Repository)
- ✅ DTOs para transferencia segura de datos
- ✅ Mappers para conversión Entity ↔ DTO
- ✅ Excepciones personalizadas
- ✅ Código documentado y limpio

---

## 🛠️ Tecnologías

### Backend
| Tecnología | Versión | Descripción |
|------------|---------|-------------|
| Java | 17 | Lenguaje de programación |
| Spring Boot | 4.0.2 | Framework principal |
| Spring Security | 7.0 | Autenticación y autorización |
| Spring Data JPA | 4.0 | Persistencia de datos |
| Hibernate | 7.2 | ORM |
| PostgreSQL | 16 | Base de datos |
| JWT (jjwt) | 0.12.5 | Tokens de autenticación |
| Lombok | 1.18 | Reducción de boilerplate |
| Maven | 3.9 | Gestión de dependencias |

### DevOps & Tools
- **Docker** - Containerización
- **Docker Compose** - Orquestación local
- **Postman** - Testing de API
- **Git** - Control de versiones

---

## 🏗️ Arquitectura
```
┌─────────────────────────────────────────────────────────┐
│                    FRONTEND (React)                     │
│                    [Próximo paso]                       │
└─────────────────────┬───────────────────────────────────┘
                      │
                      │ HTTP/JSON
                      │
┌─────────────────────▼───────────────────────────────────┐
│                  SPRING BOOT API                        │
│  ┌────────────────────────────────────────────────┐    │
│  │  Controllers (REST Endpoints)                  │    │
│  │  - AuthController (/api/auth/**)               │    │
│  │  - UserController (/api/users/**)              │    │
│  └────────────┬───────────────────────────────────┘    │
│               │                                         │
│  ┌────────────▼───────────────────────────────────┐    │
│  │  Security Layer                                │    │
│  │  - JWT Filter                                  │    │
│  │  - Role-based Access Control                   │    │
│  └────────────┬───────────────────────────────────┘    │
│               │                                         │
│  ┌────────────▼───────────────────────────────────┐    │
│  │  Services (Business Logic)                     │    │
│  │  - AuthService                                 │    │
│  │  - UserService                                 │    │
│  └────────────┬───────────────────────────────────┘    │
│               │                                         │
│  ┌────────────▼───────────────────────────────────┐    │
│  │  Repositories (Data Access)                    │    │
│  │  - UserRepository                              │    │
│  │  - RoleRepository                              │    │
│  └────────────┬───────────────────────────────────┘    │
└───────────────┼─────────────────────────────────────────┘
                │
                │ JDBC
                │
┌───────────────▼─────────────────────────────────────────┐
│           PostgreSQL Database (Docker)                  │
│  Tables: users, roles, user_roles                      │
└─────────────────────────────────────────────────────────┘
```

---

## 🚀 Instalación

### Prerequisitos

- Java 17 o superior
- Docker Desktop
- Maven 3.9+
- Git

### Pasos de Instalación

1. **Clonar el repositorio**
```bash
git clone https://github.com/TU_USUARIO/auth-microservice.git
cd auth-microservice
```

2. **Levantar base de datos PostgreSQL**
```bash
cd backend
docker-compose up -d
```

3. **Compilar el proyecto**
```bash
./mvnw clean install
```

4. **Ejecutar la aplicación**
```bash
./mvnw spring-boot:run
```

5. **Verificar que funciona**
```bash
curl http://localhost:8080/api/auth/health
# Respuesta: "Auth Service is running ✅"
```

---

## ⚙️ Configuración

### Variables de Entorno

Crea un archivo `.env` en la carpeta `backend/`:
```env
# Database
DB_HOST=localhost
DB_PORT=5434
DB_NAME=Sprng_AuthUserDB
DB_USER=authuser
DB_PASSWORD=TU_PASSWORD_AQUI

# JWT
JWT_SECRET=TU_SECRET_KEY_AQUI_256_BITS
JWT_EXPIRATION=86400000
```

### Configuración de Base de Datos

El proyecto usa PostgreSQL en Docker. Para cambiar credenciales, edita `backend/docker-compose.yml`:
```yaml
environment:
  POSTGRES_DB: ${DB_NAME:-Sprng_AuthUserDB}
  POSTGRES_USER: ${DB_USER:-authuser}
  POSTGRES_PASSWORD: ${DB_PASSWORD:-changeMe}
```

---

## 📡 Endpoints API

### Autenticación (Públicos)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/api/auth/health` | Health check del servicio |
| `POST` | `/api/auth/register` | Registrar nuevo usuario |
| `POST` | `/api/auth/login` | Iniciar sesión |

### Usuarios (Protegidos - Requieren JWT)

| Método | Endpoint | Descripción | Rol Requerido |
|--------|----------|-------------|---------------|
| `GET` | `/api/users` | Listar todos los usuarios | Autenticado |
| `GET` | `/api/users/{id}` | Obtener usuario por ID | Autenticado |
| `GET` | `/api/users/email/{email}` | Obtener usuario por email | Autenticado |
| `PUT` | `/api/users/{id}` | Actualizar usuario | Autenticado |
| `DELETE` | `/api/users/{id}` | Eliminar usuario | **ADMIN** |
| `PUT` | `/api/users/{id}/toggle` | Activar/Desactivar usuario | **ADMIN** |
| `GET` | `/api/users/count` | Contar usuarios | Autenticado |

### Ejemplos de Uso

**Registro de Usuario:**
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Juan",
    "lastName": "Pérez",
    "email": "juan@example.com",
    "password": "Password123"
  }'
```

**Login:**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "juan@example.com",
    "password": "Password123"
  }'
```

**Obtener Usuarios (con token):**
```bash
curl -X GET http://localhost:8080/api/users \
  -H "Authorization: Bearer TU_TOKEN_JWT_AQUI"
```

---

## 🧪 Testing

### Colección de Postman

Importa la colección de Postman incluida para testing completo:

1. Abre Postman
2. Importa `Auth-User-Microservice.postman_collection.json`
3. Importa `Auth-Microservice-Local.postman_environment.json`
4. Ejecuta los requests en orden

📖 **Guía completa de testing:** Ver [README_TESTING.md](backend/README_TESTING.md)

### Credenciales de Prueba

**Usuario Admin (creado automáticamente):**
- Email: `admin@authservice.com`
- Password: `Admin123`
- Rol: `ROLE_ADMIN`

---

## 🔒 Seguridad

### JWT (JSON Web Tokens)

- **Algoritmo:** HMAC-SHA256
- **Expiración:** 24 horas (configurable)
- **Header:** `Authorization: Bearer <token>`

### Encriptación de Contraseñas

- **Algoritmo:** BCrypt
- **Rounds:** 10 (por defecto)
- **Salt:** Generado automáticamente por usuario

### Control de Acceso
```
Públicos → /api/auth/**
Autenticados → /api/users/**
Solo ADMIN → DELETE /api/users/{id}
             PUT /api/users/{id}/toggle
```

---

## 📁 Estructura del Proyecto
```
auth-microservice/
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/authservice/
│   │       │   ├── config/          # Configuraciones (Security, CORS, Data Init)
│   │       │   ├── controller/      # REST Controllers
│   │       │   ├── dto/             # Data Transfer Objects
│   │       │   │   ├── request/     # Request DTOs
│   │       │   │   └── response/    # Response DTOs
│   │       │   ├── entity/          # Entidades JPA
│   │       │   ├── exception/       # Excepciones personalizadas
│   │       │   ├── repository/      # Repositorios Spring Data
│   │       │   ├── security/        # JWT y filtros de seguridad
│   │       │   ├── service/         # Lógica de negocio
│   │       │   └── util/            # Utilidades (Mappers)
│   │       └── resources/
│   │           └── application.yml  # Configuración de Spring Boot
│   ├── docker-compose.yml           # Configuración Docker
│   ├── .env                         # Variables de entorno (NO en Git)
│   ├── .env.example                 # Ejemplo de variables
│   └── README_TESTING.md            # Guía de testing
├── Auth-User-Microservice.postman_collection.json
├── Auth-Microservice-Local.postman_environment.json
└── README.md                        # Este archivo
```

---

## 🚀 Próximos Pasos

- [ ] Frontend con React
- [ ] Refresh Token implementation
- [ ] Email verification
- [ ] Password reset functionality
- [ ] Rate limiting
- [ ] API documentation with Swagger
- [ ] Docker multi-stage build
- [ ] CI/CD pipeline
- [ ] Deploy a producción

---

## 👤 Autor

**Santiago Varela**

- 📧 Email: santyvarela.03@gmail.com
- 💼 LinkedIn: [Santiago Varela](https://www.linkedin.com/in/tiagoov)
- 🐙 GitHub: [@TiagoV69](https://github.com/TiagoV69)

---

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para más detalles.

---

## 🙏 Agradecimientos

Proyecto desarrollado como parte del aprendizaje en desarrollo Full Stack y mejores prácticas en arquitectura de microservicios.

---

⭐️ Si te gusta este proyecto, ¡dale una estrella en GitHub!