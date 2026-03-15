PROYECTO: AA2_Montalvo_Penarredonda_BreynerJavier
NOMBRE: Backend Java Spring Boot para sistema de administración
LENGUAJE: Java 17
FRAMEWORK: Spring Boot 3
ARQUITECTURA: MVC
BASE DE DATOS: MySQL 8
FORMATO DE RESPUESTA: JSON y XML

==================================================
1. DESCRIPCIÓN
==================================================

Este proyecto corresponde al desarrollo del Back-end para un sistema de administración con acceso por usuario o correo y contraseña.

Incluye:

- Autenticación administrativa
- CRUD de usuarios
- CRUD de categorías
- CRUD de productos
- Consulta pública de productos
- Soporte de respuesta en formato JSON y XML
- Arquitectura MVC con buenas prácticas

==================================================
2. REQUISITOS
==================================================

- Java 17 o superior
- Maven 3.9 o superior
- MySQL 8 o MariaDB
- Visual Studio Code o Apache NetBeans
- Extensiones Java para VS Code (opcional)

==================================================
3. CREACIÓN DE BASE DE DATOS
==================================================

1. Crear la base de datos en MySQL:

CREATE DATABASE aa2_backend CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

2. Importar el archivo backup_bd.sql en MySQL.

También puede crear las tablas manualmente si lo requiere desde HeidiSQL o MySQL Workbench.

==================================================
4. CONFIGURACIÓN
==================================================

Editar el archivo:

src/main/resources/application.properties

Configurar los siguientes valores según el entorno local:

- spring.datasource.url
- spring.datasource.username
- spring.datasource.password

Ejemplo:

spring.datasource.url=jdbc:mysql://127.0.0.1:3306/aa2_backend?useSSL=false&serverTimezone=America/Bogota&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=

==================================================
5. EJECUCIÓN
==================================================

Abrir terminal en la raíz del proyecto y ejecutar:

mvn clean compile
mvn spring-boot:run

La aplicación iniciará por defecto en:

http://localhost:8080

==================================================
6. ENDPOINTS PRINCIPALES
==================================================

AUTENTICACIÓN
POST /api/auth/login

USUARIOS
GET    /api/usuarios
GET    /api/usuarios/{id}
POST   /api/usuarios
PUT    /api/usuarios/{id}
DELETE /api/usuarios/{id}

CATEGORÍAS
GET    /api/categorias
GET    /api/categorias/{id}
POST   /api/categorias
PUT    /api/categorias/{id}
DELETE /api/categorias/{id}

PRODUCTOS
GET    /api/productos
GET    /api/productos/{id}
POST   /api/productos
PUT    /api/productos/{id}
DELETE /api/productos/{id}

PÚBLICO
GET /api/publico/productos
GET /api/publico/productos/categoria/{idCategoria}

==================================================
7. AUTENTICACIÓN DE PRUEBA
==================================================

Usuario: admin
Correo: admin@universidad.com
Contraseña: Admin123*

Para acceder a los endpoints administrativos en Postman se debe usar Basic Auth con:

- Username: admin
- Password: Admin123*

==================================================
8. FORMATO XML
==================================================

Para solicitar XML en Postman o navegador, enviar el header:

Accept: application/xml

==================================================
9. OBSERVACIONES
==================================================

- El login permite autenticarse con usuario o correo.
- Los endpoints públicos permiten consultar productos desde el sitio web público.
- Los endpoints administrativos están protegidos con autenticación básica HTTP.
- El proyecto fue configurado para ejecutarse localmente con MySQL.
- Para fines de prueba académica, las credenciales del usuario administrador fueron cargadas en la base de datos local.

==================================================
10. ESTRUCTURA
==================================================

AA2_Montalvo_Penarredonda_BreynerJavier/
├── README.txt
├── backup_bd.sql
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/backend/
│   │   └── resources/
└── .vscode/

==================================================
11. HERRAMIENTAS UTILIZADAS
==================================================

- Visual Studio Code
- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- MySQL / MariaDB
- Maven
- Jackson XML
- HeidiSQL

==================================================
12. AUTOR
==================================================

Breyner Javier Montalvo Peñarredonda
