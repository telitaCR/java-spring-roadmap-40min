# 🚀 Ruta de Aprendizaje: Java & Spring Boot (De Cero a Profesional)

Plan de estudios estructurado en **sesiones enfocadas de 40 minutos** (15 min de teoría activa / 25 min de código).  
Diseñado para combinarse con el curso **"Universidad Java - De Cero a Experto (+155 hrs)"** y consolidar el conocimiento construyendo un **Sistema de Gestión de Biblioteca** (Módulos 1 y 2) que evoluciona hacia un **E-commerce de Microservicios** (Módulos 3 y 4).

---

## 📋 Método de Estudio (Regla de los 40 Minutos)

1. **Teoría Focalizada (15 min):** Ver las lecciones indicadas del curso en velocidad **1.25x – 1.5x**.
2. **Práctica Activa (25 min):** Pausar el video y escribir el código tú mismo en el IDE dentro del proyecto integrador.

---

## 🧱 Módulo 1: Fundamentos Absolutos de Java (10 Sesiones)
> **Proyecto Integrador 1:** Sistema de Biblioteca por Consola.

- [ ] **Sesión 01:** Tu primer programa y Sintaxis Base
  - *Teoría:* `public static void main`, variables, tipos primitivos (`int`, `double`, `boolean`, `String`).
  - *Práctica:* Ficha técnica de un libro impreso por consola.
- [ ] **Sesión 02:** Control de Flujo (Condicionales)
  - *Teoría:* Estructuras `if`, `else if`, `else` y `switch`.
  - *Práctica:* Cálculo de precio de alquiler con descuentos para estudiantes.
- [ ] **Sesión 03:** Bucles e Interacción por Consola
  - *Teoría:* Ciclos `for`, `while` y lectura de datos con `Scanner`.
  - *Práctica:* Menú interactivo por consola (1. Registrar, 2. Listar, 3. Salir).
- [ ] **Sesión 04:** POO I - Clases y Objetos
  - *Teoría:* Clases, objetos, atributos, métodos y constructores.
  - *Práctica:* Creación de la clase `Libro` e instanciación de objetos en el `main`.
- [ ] **Sesión 05:** POO II - Encapsulamiento
  - *Teoría:* Modificadores de acceso (`private`, `public`), Getters y Setters.
  - *Práctica:* Proteger atributos de `Libro` y agregar validaciones (precios no negativos).
- [ ] **Sesión 06:** Colecciones Básicas (`ArrayList`)
  - *Teoría:* Arreglos estáticos vs. `ArrayList`. Métodos `.add()`, `.get()`, `.size()`.
  - *Práctica:* Guardar dinámicamente múltiples libros en el menú de la biblioteca.
- [ ] **Sesión 07:** POO III - Herencia
  - *Teoría:* Reutilización de código con `extends`, superclase y subclases.
  - *Práctica:* Crear clase base `Material` y subclases `Libro` y `Revista`.
- [ ] **Sesión 08:** POO IV - Polimorfismo e Interfaces
  - *Teoría:* Contratos con `interface` y `@Override`.
  - *Práctica:* Crear interfaz `Prestable` (`prestar()`, `devolver()`) en materiales.
- [ ] **Sesión 09:** Manejo Básico de Excepciones
  - *Teoría:* Excepciones en tiempo de ejecución, bloques `try-catch-finally`.
  - *Práctica:* Proteger el menú de entradas inválidas del usuario en consola.
- [ ] **Sesión 10:** Hito 1 - Aplicación de Consola Integrada
  - *Práctica (40 min):* Ensamblar el sistema completo de biblioteca con préstamo y devolución.

---

## 🍃 Módulo 2: De Java a Spring Boot Core (12 Sesiones)
> **Proyecto Integrador 2:** Migración a Spring Boot y Persistencia con BD.

- [ ] **Sesión 11:** Build Tools (Maven / Gradle)
  - *Teoría:* Gestión de dependencias y archivo `pom.xml` / `build.gradle`.
  - *Práctica:* Crear proyecto estructurado con Maven/Gradle desde el IDE.
- [ ] **Sesión 12:** Tu primer proyecto en Spring Boot
  - *Teoría:* Spring Initializr, anotación `@SpringBootApplication`.
  - *Práctica:* Configurar y arrancar el proyecto Spring Boot de la biblioteca.
- [ ] **Sesión 13:** Inversión de Control (IoC) y Beans
  - *Teoría:* Inyección de Dependencias, `@Component`, `@Service`, `@Autowired`.
  - *Práctica:* Crear `ServicioBiblioteca` gestionado automáticamente por Spring.
- [ ] **Sesión 14:** Fundamentos de APIs REST y HTTP
  - *Teoría:* Arquitectura Cliente-Servidor, métodos HTTP (`GET`, `POST`, `PUT`, `DELETE`).
  - *Práctica:* Crear un `@RestController` con un endpoint "Hola Mundo".
- [ ] **Sesión 15:** Retornar datos JSON (`@GetMapping`)
  - *Teoría:* Serialización de objetos Java a JSON con Jackson.
  - *Práctica:* Endpoint `/api/libros` para consultar la lista de libros en web.
- [ ] **Sesión 16:** Recibir datos JSON (`@PostMapping`)
  - *Teoría:* Uso de `@RequestBody` para recepción de payloads.
  - *Práctica:* Endpoint `/api/libros` para recibir y agregar un nuevo libro.
- [ ] **Sesión 17:** Pruebas de APIs con Postman
  - *Teoría:* Cliente HTTP Postman/Insomnia, colecciones y ambientes.
  - *Práctica:* Probar y guardar peticiones de creación y lectura de libros.
- [ ] **Sesión 18:** Parámetros de Ruta y Filtros
  - *Teoría:* `@PathVariable` vs. `@RequestParam`.
  - *Práctica:* Endpoints `/api/libros/{id}` y `/api/libros?autor=nombre`.
- [ ] **Sesión 19:** Bases de Datos Relacionales y H2
  - *Teoría:* Persistencia de datos, SQL básico y BD H2 en memoria.
  - *Práctica:* Configurar consola H2 en `application.properties`.
- [ ] **Sesión 20:** Spring Data JPA & Hibernate
  - *Teoría:* ORM, anotaciones `@Entity`, `@Id`, interface `JpaRepository`.
  - *Práctica:* Mapear clase `Libro` a tabla de BD y realizar operaciones CRUD.
- [ ] **Sesión 21:** Validaciones en REST APIs
  - *Teoría:* `Jakarta Validation` (`@NotNull`, `@Size`, `@Min`).
  - *Práctica:* Validar datos de entrada al crear o actualizar libros.
- [ ] **Sesión 22:** Hito 2 - API REST Persistente Funcional
  - *Práctica (40 min):* Validar operaciones CRUD completas de la biblioteca conectada a BD.

---

## 🔒 Módulo 3: APIs Profesionales, Seguridad y JPA Avanzado (12 Sesiones)
> **Proyecto Integrador 3:** Transición a Plataforma E-Commerce con Seguridad.

- [ ] **Sesión 23:** DTOs y Mapeo de Objetos
  - *Teoría:* Patrón DTO (Data Transfer Object) y desacoplamiento de Entidades.
  - *Práctica:* Crear DTOs para Request/Response y mapearlos manualmente o con MapStruct.
- [ ] **Sesión 24:** Manejo Global de Excepciones
  - *Teoría:* `@RestControllerAdvice`, `@ExceptionHandler` y formato RFC 7807 (`ProblemDetail`).
  - *Práctica:* Centralizar los errores de la API en respuestas JSON estandarizadas.
- [ ] **Sesión 25:** Relaciones JPA (`@ManyToOne`, `@OneToMany`)
  - *Teoría:* Mapeo de tablas relacionales entre `Pedido`, `Cliente` y `Producto`.
  - *Práctica:* Implementar la entidad `Pedido` asociada a múltiples ítems de productos.
- [ ] **Sesión 26:** Consultas Avanzadas y JPQL
  - *Teoría:* `@Query`, métodos derivados en repositorios y proyecciones.
  - *Práctica:* Filtrar productos por rango de precio y ventas populares.
- [ ] **Sesión 27:** Transacciones con `@Transactional`
  - *Teoría:* ACID, propagación y aislamiento de transacciones.
  - *Práctica:* Procesar pedidos garantizando descuento de stock atómico.
- [ ] **Sesión 28:** Documentación con OpenAPI / Swagger
  - *Teoría:* Especificación OpenAPI 3 y dependencia `springdoc-openapi`.
  - *Práctica:* Generar interfaz visual interactiva de la API en `/swagger-ui.html`.
- [ ] **Sesión 29:** Introducción a Spring Security 6
  - *Teoría:* Arquitectura de filtros de seguridad, `SecurityFilterChain`.
  - *Práctica:* Proteger los endpoints de la API con autenticación básica HTTP.
- [ ] **Sesión 30:** Autenticación con JWT (JSON Web Tokens) I
  - *Teoría:* Estructura de un JWT (Header, Payload, Signature), autenticación *stateless*.
  - *Práctica:* Crear endpoint `/api/auth/login` que genere tokens firmados.
- [ ] **Sesión 31:** Autenticación con JWT II
  - *Teoría:* Interceptores y filtros personalizados (`OncePerRequestFilter`).
  - *Práctica:* Validar el token JWT enviado en el header `Authorization: Bearer`.
- [ ] **Sesión 32:** Autorización basada en Roles (RBAC)
  - *Teoría:* Roles y Autoridades (`@PreAuthorize("hasRole('ADMIN')")`).
  - *Práctica:* Restringir creación/eliminación de productos solo a administradores.
- [ ] **Sesión 33:** Testing de APIs (`@WebMvcTest`)
  - *Teoría:* Pruebas de capa web aisladas con `MockMvc`.
  - *Práctica:* Escribir tests unitarios para los controladores de productos.
- [ ] **Sesión 34:** Hito 3 - API REST Segura y Documentada
  - *Práctica (40 min):* Validar flujo completo: login → token JWT → consumo de API protegida.

---

## ☁️ Módulo 4: Microservicios, Resiliencia y Cloud (10 Sesiones)
> **Proyecto Integrador 4:** Sistema Distribuido de E-Commerce.

- [ ] **Sesión 35:** Descomposición en Microservicios
  - *Teoría:* Domain-Driven Design (DDD) básico y Bounded Contexts.
  - *Práctica:* Dividir monolito en: *Product-Service*, *Order-Service* y *Notification-Service*.
- [ ] **Sesión 36:** Comunicación Síncrona (`RestClient` / `Feign`)
  - *Teoría:* Consumo de APIs REST entre microservicios.
  - *Práctica:* Consultar stock desde *Order-Service* hacia *Product-Service*.
- [ ] **Sesión 37:** Migraciones de Base de Datos con Flyway
  - *Teoría:* Control de versiones de esquemas de BD relacionales.
  - *Práctica:* Crear scripts `V1__init.sql` y `V2__add_fields.sql` en cada servicio.
- [ ] **Sesión 38:** Mensajería Asíncrona con Apache Kafka I
  - *Teoría:* Event-Driven Architecture, Topics, Producers y Consumers.
  - *Práctica:* Configurar Kafka con Docker y enviar eventos `OrderCreatedEvent`.
- [ ] **Sesión 39:** Mensajería Asíncrona con Apache Kafka II
  - *Teoría:* Consumo de eventos resiliente con `@KafkaListener`.
  - *Práctica:* Escuchar eventos en *Notification-Service* para simular envío de emails.
- [ ] **Sesión 40:** Resiliencia con Resilience4j
  - *Teoría:* Patrón Circuit Breaker (Cortacircuitos) y Fallback.
  - *Práctica:* Evitar caídas en cascada cuando el servicio de productos no responde.
- [ ] **Sesión 41:** Caché de Alto Rendimiento con Redis
  - *Teoría:* Estrategias de Caché (`@Cacheable`, `@CacheEvict`).
  - *Práctica:* Almacenar en Redis las consultas del catálogo de productos.
- [ ] **Sesión 42:** Contenerización con Docker
  - *Teoría:* Imágenes, Contenedores y `Dockerfile` multi-etapa.
  - *Práctica:* Empaquetar cada microservicio en una imagen Docker ligera.
- [ ] **Sesión 43:** Orquestación Local con Docker Compose
  - *Teoría:* Definición de servicios, redes e infraestructuras en `docker-compose.yml`.
  - *Práctica:* Levantar PostgreSQL, Redis, Kafka y Microservicios con un solo comando.
- [ ] **Sesión 44:** Hito 4 - Sistema Distribuido Completo
  - *Práctica (40 min):* Ejecutar prueba E2E (End-to-End) en el ecosistema de microservicios.

---

## 🛠️ Herramientas Recomendadas

- **JDK:** Java 17 o Java 21 LTS.
- **IDE:** IntelliJ IDEA Community Edition o VS Code.
- **Cliente HTTP:** Postman o Insomnia.
- **Infraestructura:** Docker Desktop.