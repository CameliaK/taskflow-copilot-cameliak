# Arquitectura de TaskFlow

Esta guía presenta cómo se organiza la API y sigue una petición real desde HTTP hasta la
persistencia. La aplicación es Spring Boot y su paquete raíz es `com.taskflow`.

## Capas y paquetes

El flujo habitual es **controller → service → repository → base de datos**. El modelo contiene
entidades y reglas del dominio; DTOs y mappers definen los límites de entrada y salida.

| Paquete | Responsabilidad |
| --- | --- |
| `com.taskflow.controller` | Adaptar HTTP a llamadas de servicio y devolver respuestas DTO. `TaskController` y `ProjectController` manejan tareas y proyectos; `AuthController` expone registro y autenticación; `InfoController` publica metadatos. |
| `com.taskflow.service` | Orquestar casos de uso sin depender de HTTP. `TaskService` trabaja con tareas, `ProjectService` con proyectos y sus tareas, `AuthService` con registro/login, y `ReportService` con reportes. `JpaUserDetailsService` conecta la carga de usuarios de Spring Security con la persistencia. |
| `com.taskflow.repository` | Contratos Spring Data JPA: `TaskRepository`, `ProjectRepository` y `UserRepository`. Spring proporciona sus implementaciones en ejecución. |
| `com.taskflow.model` | Entidades y tipos del dominio: `Task`, `Project`, `User`, `TaskStatus`, `Priority` y `Role`. `Task` contiene comportamiento además de su mapeo JPA. |
| `com.taskflow.dto` y `com.taskflow.dto.auth` | Contratos HTTP de entrada/salida, normalmente records con validación: por ejemplo, `TaskRequest` y `TaskResponse`, además de los DTOs de autenticación. No se devuelven entidades JPA desde los controladores. |
| `com.taskflow.mapper` | Conversión manual entre DTOs y dominio. `TaskMapper` también dirige la creación a la factoría de `Task`. |
| `com.taskflow.security` y `com.taskflow.config` | Validación de JWT y configuración de seguridad. `JwtService`, `JwtAuthenticationFilter` y `ProjectSecurity` implementan piezas de seguridad; `SecurityConfig` declara la cadena y `DataSeeder` prepara datos de ejemplo. |
| `com.taskflow.advice` y `com.taskflow.exception` | `GlobalExceptionHandler` convierte excepciones conocidas a respuestas HTTP uniformes; las excepciones propias representan recursos ausentes y errores de validación o estado. |

El arranque de Spring Boot está en `src/main/java/com/taskflow/TaskflowApiApplication.java`. La UI estática
se sirve desde `src/main/resources/static/`.

## Recorrido de `POST /projects/{projectId}/tasks`

1. **Entrada HTTP:** `TaskController.createTask` recibe `projectId` de la ruta y un `TaskRequest` JSON.
   `@Valid` aplica la validación de forma declarada en el DTO, como título no vacío y longitud entre
   3 y 120, y prioridad obligatoria.
2. **Comprobación del proyecto:** el controlador consulta `ProjectService.buscarPorId(projectId)`.
   Si no existe, lanza `ProjectNotFoundException`; no se intenta guardar la tarea.
3. **Caso de uso:** el controlador pasa el DTO y el ID de la ruta a `TaskService.crear`. El ID del
   proyecto no se toma del cuerpo: `TaskRequest` contiene los campos editables por el cliente, pero no
   ID, estado ni proyecto.
4. **Conversión y reglas del dominio:** `TaskService` llama a
   `TaskMapper.aEntidadNueva(request, projectId)`. El mapper invoca `Task.crear`, que produce una
   entidad nueva con ID aún nulo y estado `TODO`. La factoría valida las reglas de creación, incluida
   la prohibición de una fecha límite pasada; si falla, `TaskValidationException` asciende al advice.
5. **Persistencia:** `TaskService` llama a `TaskRepository.save`. Spring Data JPA persiste la entidad
   `Task` en la tabla `tasks`; la base de datos genera el ID (`IDENTITY`) y JPA lo devuelve en la
   entidad guardada. La relación requiere un proyecto válido mediante `project_id`.
6. **Respuesta:** el controlador construye el encabezado `Location` con `/tasks/{id}` y convierte la
   entidad mediante `TaskMapper.aResponse` a `TaskResponse`. La respuesta es `201 Created` con el DTO
   serializado como JSON; la entidad no sale de la capa web.

El flujo puede leerse en `src/main/java/com/taskflow/controller/TaskController.java`,
`src/main/java/com/taskflow/service/TaskService.java`,
`src/main/java/com/taskflow/mapper/TaskMapper.java`,
`src/main/java/com/taskflow/model/Task.java` y
`src/main/java/com/taskflow/repository/TaskRepository.java`. Los errores de validación del cuerpo
producen `400`; un proyecto inexistente, `404`. `GlobalExceptionHandler` centraliza esos errores en
`ErrorResponse`.

## Dónde viven las reglas de negocio

Las reglas que dependen del estado y los datos de una tarea pertenecen a `Task`, junto a esos datos:

- `Task.crear` valida la fecha límite al crear y establece el estado inicial `TODO`.
- El constructor de `Task` valida invariantes como el título y el proyecto, pero permite rehidratar
  registros cuya fecha ya pasó.
- `Task.setStatus` impide pasar a `DONE` sin responsable; `Task.estaVencida` determina si una tarea
  está vencida.

`TaskRequest` aplica validaciones de forma en la frontera HTTP; no sustituye las reglas del dominio.
`TaskService` orquesta el caso de uso y traduce la excepción de cambio de estado a
`TaskStateException`, que `GlobalExceptionHandler` presenta como `422`. La validación de existencia
del proyecto al crear una tarea ocurre en `TaskController`. Para proyectos, la regla de propietario
al borrar se verifica antes de ejecutar el caso de uso, con `ProjectSecurity` y `@PreAuthorize` en
`ProjectController`.

## Seguridad con JWT

`SecurityConfig` configura la aplicación como **stateless**: el servidor no mantiene sesión y las
rutas protegidas requieren el encabezado `Authorization: Bearer <token>`. Registro/login (`/auth/**`),
documentación, consola H2, `/info` y ciertos recursos estáticos son públicos; el resto requiere
autenticación. Los endpoints distinguen `401` (falta autenticación válida) de `403` (hay usuario
autenticado, pero no permiso).

El inicio del flujo de autenticación está en `AuthController` y `AuthService`. Al registrar, el
password se guarda hasheado con BCrypt. Al iniciar sesión, `AuthenticationManager` comprueba las
credenciales mediante `JpaUserDetailsService`, que carga el usuario desde `UserRepository`; si son
válidas, `JwtService` emite un token firmado con el username como sujeto y una fecha de expiración.
El payload de un JWT está codificado, no cifrado: no debe tratarse como almacenamiento de datos
secretos.

En cada petición protegida, `JwtAuthenticationFilter` corre antes del controlador. Si encuentra un
Bearer, `JwtService` verifica firma y expiración; el filtro carga los detalles actuales del usuario,
valida el token y coloca su autenticación y authorities en el `SecurityContext`. Sin token, la
petición sigue anónima y la cadena de autorización responderá `401` si la ruta está protegida. Un
token inválido o expirado también produce `401`. La regla dependiente de datos para borrar proyectos
usa el rol `ADMIN` o comprueba que la persona autenticada sea propietaria; está expresada en
`ProjectController` y `ProjectSecurity`.

## Organización de los tests

Las pruebas se agrupan bajo `src/test/java/com/taskflow/` por el alcance que cubren:

- **Unitarias (`unit`):** JUnit y Mockito sin contexto Spring. `TaskValidationTest` prueba reglas del
  dominio; `TaskServiceTest` prueba la orquestación aislando el repositorio; `ReportServiceTest`
  cubre el servicio de reportes. Por ejemplo:
  `src/test/java/com/taskflow/unit/TaskValidationTest.java` y
  `src/test/java/com/taskflow/unit/TaskServiceTest.java`.
- **Slices (`slice`):** `TaskControllerTest` y `ProjectControllerTest` usan `@WebMvcTest` para probar
  la capa HTTP con servicios simulados; `TaskRepositoryTest` usa `@DataJpaTest` con H2 para probar
  mapeos y consultas Spring Data. Ejemplos:
  `src/test/java/com/taskflow/slice/TaskControllerTest.java` y
  `src/test/java/com/taskflow/slice/TaskRepositoryTest.java`.
- **Integración (`integration`):** `@SpringBootTest` prueba componentes conectados. Aquí están
  `AuthControllerTest`, `SecurityRulesTest`, `FlujoCompletoE2ETest`, `InfoControllerTest` y
  `TaskflowApiApplicationTests`; cubren autenticación, permisos, flujo completo y arranque.
  Ejemplo: `src/test/java/com/taskflow/integration/FlujoCompletoE2ETest.java`.
- **Integración opcional con PostgreSQL:** `TaskRepositoryPostgresIT` ejecuta pruebas JPA contra un
  contenedor PostgreSQL con Testcontainers. Requiere Docker y la bandera `docker.tests=true`; queda
  fuera de la ejecución normal de `mvn -q test`. Archivo:
  `src/test/java/com/taskflow/integration/TaskRepositoryPostgresIT.java`.

La suite habitual se ejecuta con `mvn -q test`. Los tests de integración suelen usar el perfil `test`
y H2 en memoria; los slices de JPA crean su esquema aislado y no cargan el seeder.
