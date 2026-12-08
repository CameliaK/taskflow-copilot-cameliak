# Copilot CLI Session

> [!NOTE]
> - **Session ID:** `a483d5f9-8309-49c4-a72d-96426aaddf07`  
> - **Started:** 7/12/2026, 1:56:59 p.m.  
> - **Duration:** 57s  
> - **Exported:** 7/12/2026, 1:57:56 p.m.  

---

<sub>2s</sub>

### User

Lee los comentarios de la revision de Copilot en el pull request abierto de la rama feature/unassigned de este repositorio. Aplica solo los que no pidan probar el orden en TaskControllerTest, ni tocar archivos fuera de specs/overdue.md, specs/unassigned.md, TaskService.java, TaskController.java, TaskServiceTest.java y TaskControllerTest.java, ni modificar tests que existian en main. Ademas, en specs/overdue.md cambia el texto 'el JSON trae las tareas en orden' por 'el JSON trae el id y el title de las tareas que devuelve el servicio (el orden se prueba en el unit)'. Al terminar corre mvn -q test y dime que comentarios aplicaste y cuales no, con el motivo.

---

<sub>6s</sub>

### `powershell`

**Comprueba rama y cambios locales**

<details>
<summary>Arguments</summary>

```json
{
  "command": "git status --short --branch; git branch --show-current",
  "description": "Comprueba rama y cambios locales"
}
```

</details>

<details>
<summary>5 lines</summary>

```
## feature/unassigned...origin/feature/unassigned
?? evidencia/dia2/
feature/unassigned
<shellId: 0 completed with exit code 0>

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>5s</sub>

### `rg`

**TaskService|TaskController|el JSON trae las tareas en orden**

`"TaskService|TaskController|el JSON trae las tareas en orden" in **/{TaskService.java,TaskController.java,TaskServiceTest.java,TaskControllerTest.java,overdue.md,unassigned.md}`

<details>
<summary>7 matches</summary>

```
.\src\main\java\com\taskflow\controller\TaskController.java
.\specs\overdue.md
.\specs\unassigned.md
.\src\test\java\com\taskflow\unit\TaskServiceTest.java
.\src\main\java\com\taskflow\service\TaskService.java
.\src\test\java\com\taskflow\slice\TaskControllerTest.java

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>12s</sub>

### `github-mcp-server-list_pull_requests`

<details>
<summary>Arguments</summary>

```json
{
  "owner": "CameliaK",
  "repo": "taskflow-copilot-cameliak",
  "head": "CameliaK:feature/unassigned",
  "state": "open",
  "perPage": 10,
  "page": 1,
  "fields": [
    "number",
    "title",
    "head",
    "base",
    "html_url"
  ]
}
```

</details>

```
[{"number":1,"title":"GET /tasks/overdue y GET /tasks/unassigned","html_url":"https://github.com/CameliaK/taskflow-copilot-cameliak/pull/1","head":{"ref":"feature/unassigned","sha":"4c336addf799c6c5d65c23422fd3754ecca23e22","repo":{"full_name":"CameliaK/taskflow-copilot-cameliak"}},"base":{"ref":"main","sha":"1053df48500143caa67a1ca27bc28c8eac9088d5","repo":{"full_name":"CameliaK/taskflow-copilot-cameliak"}}}]

[cost: 1% used · $0.30 left]
```


---

<sub>11s</sub>

### `github-mcp-server-pull_request_read`

<details>
<summary>Arguments</summary>

```json
{
  "method": "get",
  "owner": "CameliaK",
  "repo": "taskflow-copilot-cameliak",
  "pullNumber": 1
}
```

</details>

```
{"additions":236,"base":{"ref":"main","repo":{"full_name":"CameliaK/taskflow-copilot-cameliak"},"sha":"1053df48500143caa67a1ca27bc28c8eac9088d5"},"body":"Implementa specs/overdue.md y specs/unassigned.md. Revisado con el checklist del martes.","changed_files":6,"commits":5,"created_at":"2026-12-07T19:56:09Z","draft":false,"head":{"ref":"feature/unassigned","repo":{"full_name":"CameliaK/taskflow-copilot-cameliak"},"sha":"4c336addf799c6c5d65c23422fd3754ecca23e22"},"html_url":"https://github.com/CameliaK/taskflow-copilot-cameliak/pull/1","mergeable_state":"clean","merged":false,"number":1,"state":"open","title":"GET /tasks/overdue y GET /tasks/unassigned","updated_at":"2026-12-07T19:56:09Z","user":{"avatar_url":"https://avatars.githubusercontent.com/u/133041902?v=4","id":133041902,"login":"CameliaK","profile_url":"https://github.com/CameliaK"}}

[cost: 1% used · $0.30 left]
```


---

<sub>12s</sub>

### `github-mcp-server-pull_request_read`

<details>
<summary>Arguments</summary>

```json
{
  "method": "get_review_comments",
  "owner": "CameliaK",
  "repo": "taskflow-copilot-cameliak",
  "pullNumber": 1,
  "perPage": 100
}
```

</details>

```
{"pageInfo":{"hasNextPage":false,"hasPreviousPage":false},"review_threads":[],"totalCount":0}

[cost: 1% used · $0.30 left]
```


---

<sub>15s</sub>

### `github-mcp-server-pull_request_read`

<details>
<summary>Arguments</summary>

```json
{
  "method": "get_reviews",
  "owner": "CameliaK",
  "repo": "taskflow-copilot-cameliak",
  "pullNumber": 1,
  "perPage": 100,
  "page": 1
}
```

</details>

```
[]

[cost: 1% used · $0.30 left]
```


---

<sub>15s</sub>

### `github-mcp-server-pull_request_read`

<details>
<summary>Arguments</summary>

```json
{
  "method": "get_comments",
  "owner": "CameliaK",
  "repo": "taskflow-copilot-cameliak",
  "pullNumber": 1,
  "perPage": 100,
  "page": 1
}
```

</details>

```
[]

[cost: 1% used · $0.30 left]
```


---

<sub>15s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\specs\\overdue.md.**

`C:\Users\kirbi\taskflow-copilot-cameliak\specs\overdue.md`

<details>
<summary>31 lines</summary>

```
# Especificación — `GET /tasks/overdue`

## Qué

Un endpoint que lista las tareas vencidas de todos los proyectos, para ver de un vistazo qué se
atrasó sin revisar proyecto por proyecto.

## Reglas

1. Una tarea está vencida si `Task.estaVencida()` devuelve `true` (ya existe: tiene `dueDate`, la
   fecha ya pasó y el estado no es `DONE`). No reimplementes la regla: úsala.
2. Orden: por `dueDate` ascendente (la más vencida primero). Usa el comparador que ya existe,
   `TaskOrders.POR_FECHA`.
3. Respuesta: `200` con una lista de `TaskResponse` (el mismo DTO que `GET /tasks`, vía
   `TaskMapper.aResponse`). Si no hay vencidas, `200` con `[]`.
4. Seguridad: igual que el resto de `/tasks` (sin token → `401`). No cambies `SecurityConfig`.

## Dónde

- Método nuevo en `TaskService`: `public List<Task> vencidas()`.
- Endpoint nuevo en `TaskController`: `@GetMapping("/tasks/overdue")`. Ojo: tiene que declararse de
  forma que no lo capture `GET /tasks/{id}` (hoy `GET /tasks/overdue` responde `400` con «El
  parámetro 'id' tiene un valor ilegible»).

## Tests que deben existir al terminar

- Unit en `TaskServiceTest`: devuelve solo vencidas y en orden; una tarea `DONE` con fecha pasada NO
  aparece; una sin `dueDate` NO aparece.
- Slice en `TaskControllerTest`: `GET /tasks/overdue` responde `200` y el JSON trae las tareas en orden.

## Resultado esperado con la semilla

Con la app arrancada con el perfil `h2`, `GET /tasks/overdue` devuelve una sola tarea: la `7`
(«Corregir bug de fechas», `IN_PROGRESS`, vencida ayer). Las tareas `2` y `8` también tienen fecha
pasada, pero están `DONE`.

## Restricciones

- No modifiques ningún test existente.
- No toques archivos fuera de `TaskService.java`, `TaskController.java`, `TaskServiceTest.java` y
  `TaskControllerTest.java`.
- Al terminar, `mvn -q test` tiene que pasar completo.


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>15s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\specs\\unassigned.md.**

`C:\Users\kirbi\taskflow-copilot-cameliak\specs\unassigned.md`

<details>
<summary>39 lines</summary>

```
# Especificación — `GET /tasks/unassigned`

## Qué

Un endpoint que lista las tareas sin responsable de todos los proyectos, para repartirlas.

## Reglas

1. Una tarea está sin responsable si `assigneeId` es `null`. La regla ya existe como predicado:
   `ReportService.SIN_ASIGNAR`. Úsalo; no escribas otra vez `t.getAssigneeId() == null`.
2. Entran tareas en cualquier estado (`TODO`, `IN_PROGRESS` o `DONE`): la regla es solo el responsable.
3. Orden: por `dueDate` ascendente, con las que no tienen fecha al final. Es exactamente
   `TaskOrders.POR_FECHA`: úsalo.
4. Respuesta: `200` con una lista de `TaskResponse` (vía `TaskMapper.aResponse`). Si no hay tareas sin
   responsable, `200` con `[]`.
5. Seguridad: igual que el resto de `/tasks` (sin token → `401`). No cambies `SecurityConfig`.

## Dónde

- Método nuevo en `TaskService`: `public List<Task> sinResponsable()`. No lo confundas con
  `ReportService.sinAsignar()`, que devuelve un conteo (`long`) y no se toca.
- Endpoint nuevo en `TaskController`: `@GetMapping("/tasks/unassigned")`, junto a `GET /tasks/overdue`.
  Spring elige la ruta literal `/tasks/unassigned` antes que la plantilla `/tasks/{id}` sin importar
  en qué orden estén declarados los métodos: **no escribas comentarios sobre el orden de declaración**.

## Tests que deben existir al terminar

- Unit en `TaskServiceTest`, dentro de un `@Nested` llamado `SinResponsable`:
  - con el repositorio devolviendo, **en este orden**, una tarea sin responsable con fecha en 10 días,
    una con responsable, una sin responsable sin fecha y una sin responsable con fecha en 2 días,
    `sinResponsable()` devuelve exactamente las tres sin responsable en el orden: la de 2 días, la de
    10 días y la sin fecha. Compara los ids en orden (`assertEquals(List.of(...), ids)`).
    Este test tiene que **fallar** si alguien quita el `.sorted(...)` del servicio.
  - con el repositorio devolviendo solo tareas con responsable, devuelve una lista vacía.
- Slice en `TaskControllerTest`: `GET /tasks/unassigned` responde `200` y el JSON trae el `id` y el
  `assigneeId` (`null`) de lo que devuelve `taskService.sinResponsable()`. **No pruebes el orden en el
  slice**: ahí la lista la inventa el mock, así que el orden solo se prueba en el unit.

## Resultado esperado con la semilla

Con la app arrancada con el perfil `h2`, `GET /tasks/unassigned` devuelve dos tareas, en este orden:
la `4` («Escribir tests MockMvc», vence en 7 días) y la `6` («Publicar en la tienda», vence en 10 días).

## Restricciones

- No modifiques ningún test existente.
- No toques archivos fuera de `TaskService.java`, `TaskController.java`, `TaskServiceTest.java` y
  `TaskControllerTest.java`.
- No escribas comentarios que afirmen algo que no verificaste.
- Al terminar, `mvn -q test` tiene que pasar completo.


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>15s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\src\\main\\java\\com\\taskflow\\service\\TaskService.java.**

`C:\Users\kirbi\taskflow-copilot-cameliak\src\main\java\com\taskflow\service\TaskService.java`

<details>
<summary>126 lines</summary>

```
package com.taskflow.service;

import com.taskflow.dto.TaskRequest;
import com.taskflow.exception.TaskNotFoundException;
import com.taskflow.exception.TaskStateException;
import com.taskflow.exception.TaskValidationException;
import com.taskflow.mapper.TaskMapper;
import com.taskflow.model.Priority;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * TaskService — la capa de negocio de las tareas. Orquesta; las reglas viven en Task (título 3-120,
 * projectId obligatorio, dueDate no en el pasado al crear, no DONE sin assignee).
 *
 * Piezas clave:
 *   - crear(...) recibe el projectId del PATH (no un id fijo) y arma la entidad con el TaskMapper
 *     (que pasa por la factory Task.crear).
 *   - reemplazar (PUT), eliminar (DELETE) y cambiarStatus (PATCH); completar(...) DELEGA en
 *     cambiarStatus.
 *   - cambiarStatus TRADUCE la checked TaskValidationException que lanza setStatus a la unchecked
 *     TaskStateException -> el advice la mapea a 422. Sin tocar el dominio.
 *
 * La existencia del proyecto al crear (404) se valida en el controller (contra ProjectService): este
 * service no depende del repositorio de proyectos, y así el filtrado por proyecto vive solo en
 * ProjectService.tareasDe.
 */
@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    /**
     * Crea una tarea a partir del DTO de entrada y el projectId del PATH. El TaskMapper pasa por la
     * factory Task.crear (status=TODO, id=null, regla "dueDate no en el pasado"); el repositorio le
     * asigna el id en save. La checked sube al advice si el título o la fecha no cumplen (-> 400).
     */
    public Task crear(TaskRequest request, Long projectId) throws TaskValidationException {
        Task nueva = TaskMapper.aEntidadNueva(request, projectId);
        return repository.save(nueva);
    }

    /**
     * Reemplazo COMPLETO (PUT): busca la tarea (404 si no existe), y arma una tarea rehidratada con el
     * MISMO id, conservando status y projectId actuales; el resto viene del request. save hace upsert.
     */
    public Task reemplazar(Long id, TaskRequest request) throws TaskValidationException {
        Task actual = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        Task reemplazo = TaskMapper.aReemplazo(id, actual.getStatus(), actual.getProjectId(), request);
        return repository.save(reemplazo);
    }

    /**
     * Elimina una tarea (DELETE): existe -> borra (204 en el controller); no existe -> TaskNotFound
     * -> el advice responde 404. El findById previo hace explícito el "no existe" (vía Optional).
     */
    public void eliminar(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        repository.deleteById(id);
    }

    /**
     * Cambia el estado (PATCH): busca la tarea (404 si no existe) y aplica setStatus, que puede lanzar
     * la CHECKED TaskValidationException por la regla "no DONE sin assignee". La CAPTURA y la TRADUCE
     * a la unchecked TaskStateException -> el advice la mapea a 422. El dominio (setStatus) no se toca.
     */
    public Task cambiarStatus(Long id, TaskStatus nuevoStatus) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        try {
            task.setStatus(nuevoStatus);
        } catch (TaskValidationException e) {
            throw new TaskStateException(e.getMessage());
        }
        return repository.save(task);
    }

    /**
     * Completa una tarea (la pasa a DONE). DELEGA en cambiarStatus(id, DONE): un
     * solo camino para "cambiar de estado", que además hereda la traducción a 422.
     */
    public Task completar(Long id) {
        return cambiarStatus(id, TaskStatus.DONE);
    }

    /**
     * Lista todas las tareas ordenadas con la estrategia POR_URGENCIA (reuso LITERAL de la Strategy de
     * TaskOrders): vencidas primero, luego prioridad HIGH->LOW, luego fecha ascendente (nulls al final).
     */
    public List<Task> listar() {
        return repository.findAll().stream()
                .sorted(TaskOrders.POR_URGENCIA)
                .toList();
    }

    /** Lista las tareas vencidas, primero las que llevan más tiempo vencidas. */
    public List<Task> vencidas() {
        return repository.findAll().stream()
                .filter(Task::estaVencida)
                .sorted(TaskOrders.POR_FECHA)
                .toList();
    }

    /** Lista las tareas sin responsable, ordenadas por fecha límite ascendente. */
    public List<Task> sinResponsable() {
        return repository.findAll().stream()
                .filter(ReportService.SIN_ASIGNAR)
                .sorted(TaskOrders.POR_FECHA)
                .toList();
    }

    /** Filtra las tareas por estado (?status=). '==' entre enums es seguro. */
    public List<Task> porEstado(TaskStatus status) {
        return repository.findAll().stream()
                .filter(t -> t.getStatus() == status)
                .toList();
    }

    /** Busca una tarea por id: delega en el repositorio y deja subir el Optional TAL CUAL. */
    public Optional<Task> buscarPorId(Long id) {
        return repository.findById(id);
    }

    /** Filtro por prioridad (?priority=): MISMO patrón que porEstado. */
    public List<Task> porPrioridad(Priority priority) {
        return repository.findAll().stream()
                .filter(t -> t.getPriority() == priority)
                .toList();
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>15s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\src\\main\\java\\com\\taskflow\\controller\\TaskController.java.**

`C:\Users\kirbi\taskflow-copilot-cameliak\src\main\java\com\taskflow\controller\TaskController.java`

<details>
<summary>142 lines</summary>

```
package com.taskflow.controller;

import com.taskflow.dto.TaskRequest;
import com.taskflow.dto.TaskResponse;
import com.taskflow.dto.TaskStatusUpdateRequest;
import com.taskflow.exception.ProjectNotFoundException;
import com.taskflow.exception.TaskNotFoundException;
import com.taskflow.exception.TaskValidationException;
import com.taskflow.mapper.TaskMapper;
import com.taskflow.model.Priority;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.service.ProjectService;
import com.taskflow.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * TaskController — la PUERTA HTTP de las tareas: CRUD completo, y la entidad Task NO sale por la
 * puerta: toda firma habla en DTOs (TaskRequest / TaskResponse).
 *
 * Contrato de responsabilidades: el controller traduce HTTP <-> dominio y delega. Además de
 * TaskService, inyecta ProjectService para el cableo Task↔Project (validar que el
 * proyecto exista al crear una tarea bajo su path).
 *
 * La checked TaskValidationException se declara con throws y SUBE al GlobalExceptionHandler (que la
 * mapea a 400). No se atrapa aquí porque tiene un handler global esperándola: una excepción se
 * maneja en la capa que PUEDE hacer algo con ella, y ésa es el advice.
 */
@RestController
@Tag(name = "Tasks", description = "CRUD de tareas: crear bajo un proyecto, leer, reemplazar, cambiar estado y borrar.")
public class TaskController {

    private final TaskService taskService;
    private final ProjectService projectService;

    public TaskController(TaskService taskService, ProjectService projectService) {
        this.taskService = taskService;
        this.projectService = projectService;
    }

    /** GET /tasks — todas o filtradas por ?status= / ?priority=. Devuelve TaskResponse. */
    @Operation(summary = "Lista tareas",
            description = "Todas las tareas, o filtradas por ?status= / ?priority=. Devuelve TaskResponse.")
    @GetMapping("/tasks")
    public List<TaskResponse> getTasks(
            @RequestParam(name = "status", required = false) TaskStatus status,
            @RequestParam(name = "priority", required = false) Priority priority) {
        List<Task> tareas;
        if (status != null) {
            tareas = taskService.porEstado(status);
        } else if (priority != null) {                 // mismo patrón que ?status=
            tareas = taskService.porPrioridad(priority);
        } else {
            tareas = taskService.listar();
        }
        return tareas.stream().map(TaskMapper::aResponse).toList();
    }

    /** GET /tasks/overdue — tareas vencidas, ordenadas por fecha límite ascendente. */
    @Operation(summary = "Lista las tareas vencidas",
            description = "Devuelve las tareas vencidas de todos los proyectos, primero la más antigua.")
    @GetMapping("/tasks/overdue")
    public List<TaskResponse> getOverdueTasks() {
        return taskService.vencidas().stream().map(TaskMapper::aResponse).toList();
    }

    /** GET /tasks/unassigned — tareas sin responsable, ordenadas por fecha límite. */
    @Operation(summary = "Lista las tareas sin responsable",
            description = "Devuelve las tareas sin responsable de todos los proyectos, ordenadas por fecha límite.")
    @GetMapping("/tasks/unassigned")
    public List<TaskResponse> getUnassignedTasks() {
        return taskService.sinResponsable().stream().map(TaskMapper::aResponse).toList();
    }

    /** GET /tasks/{id} — 200 con TaskResponse, o 404 uniforme (orElseThrow -> advice). */
    @Operation(summary = "Obtiene una tarea por id",
            description = "200 con el TaskResponse; 404 uniforme si el id no existe.")
    @GetMapping("/tasks/{id}")
    public TaskResponse getTaskPorId(@PathVariable("id") Long id) {
        Task task = taskService.buscarPorId(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        return TaskMapper.aResponse(task);
    }

    /**
     * POST /projects/{projectId}/tasks — crea una tarea bajo un proyecto. 201 + header Location
     * apuntando a donde el recurso SE LEE (/tasks/{id}), no a la URL de creación. @Valid dispara Bean
     * Validation (400 si falla). Cableo: si el proyecto no existe -> 404 (ProjectNotFoundException).
     */
    @Operation(summary = "Crea una tarea dentro de un proyecto",
            description = "El proyecto debe existir (404 si no). La tarea nace en estado TODO.")
    @PostMapping("/projects/{projectId}/tasks")
    public ResponseEntity<TaskResponse> createTask(@PathVariable("projectId") Long projectId,
                                                   @Valid @RequestBody TaskRequest request)
            throws TaskValidationException {
        projectService.buscarPorId(projectId)
                .orElseThrow(() -> new ProjectNotFoundException(projectId));
        Task creada = taskService.crear(request, projectId);
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/tasks/{id}")
                .buildAndExpand(creada.getId())
                .toUri();
        return ResponseEntity.created(location).body(TaskMapper.aResponse(creada));
    }

    /** PUT /tasks/{id} — reemplazo COMPLETO. 200 con TaskResponse; 404 si no existe. */
    @Operation(summary = "Reemplaza una tarea por completo",
            description = "Semántica PUT: conserva id, status y projectId; el resto viene del cuerpo.")
    @PutMapping("/tasks/{id}")
    public TaskResponse updateTask(@PathVariable("id") Long id,
                                   @Valid @RequestBody TaskRequest request)
            throws TaskValidationException {
        Task actualizada = taskService.reemplazar(id, request);
        return TaskMapper.aResponse(actualizada);
    }

    /** DELETE /tasks/{id} — 204 No Content; 404 uniforme si no existe (advice). */
    @Operation(summary = "Borra una tarea",
            description = "204 No Content; 404 uniforme si la tarea no existe.")
    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable("id") Long id) {
        taskService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * PATCH /tasks/{id}/status — cambia SOLO el estado. 200 con TaskResponse; 404 si no existe; y
     * 422 si la regla de estado lo prohíbe (DONE sin assignee), vía TaskStateException.
     */
    @Operation(summary = "Cambia el estado de una tarea",
            description = "TODO/IN_PROGRESS/DONE. Pasar a DONE sin responsable responde 422.")
    @PatchMapping("/tasks/{id}/status")
    public TaskResponse patchStatus(@PathVariable("id") Long id,
                                    @Valid @RequestBody TaskStatusUpdateRequest request) {
        Task actualizada = taskService.cambiarStatus(id, request.status());
        return TaskMapper.aResponse(actualizada);
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>15s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\src\\test\\java\\com\\taskflow\\unit\\TaskServiceTest.java.**

`C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\unit\TaskServiceTest.java`

<details>
<summary>199 lines</summary>

```
package com.taskflow.unit;

import com.taskflow.dto.TaskRequest;
import com.taskflow.exception.TaskNotFoundException;
import com.taskflow.exception.TaskStateException;
import com.taskflow.exception.TaskValidationException;
import com.taskflow.model.Priority;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.repository.TaskRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * TaskServiceTest — UNIT PURO con Mockito: aquí NO arranca Spring — la clase corre en MILISEGUNDOS.
 *
 * Por qué Mockito: TaskRepository es una interfaz cuya única implementación es un proxy de Spring Data
 * respaldado por una BD. Un *fake* en memoria (rápido y determinista) también sería legítimo, pero no
 * existe: para probar el service EN AISLAMIENTO no hay implementación de juguete que instanciar
 * -> por eso existe Mockito: el mock SUSTITUYE al fake cuando el colaborador real exige infraestructura.
 *
 * Reglas aplicadas:
 *   - @ExtendWith(MockitoExtension.class): sin ella, @Mock queda null.
 *   - Los DATOS (Task) se construyen DE VERDAD con el constructor de rehidratación; SOLO el COLABORADOR
 *     (el repository) se mockea.
 *   - MockitoExtension corre en strict-stubs: un when(...) que ningún camino usa FALLA la clase
 *     (UnnecessaryStubbingException) -> aquí cada stub tiene propósito.
 */
@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private com.taskflow.service.TaskService service;

    private static final Long PROYECTO = 1L;

    @Nested
    @DisplayName("crear")
    class Crear {

        @Test
        void crear_valida_delegaEnSaveYDevuelveTareaConId() throws TaskValidationException {
            // El request pasa por TaskMapper.aEntidadNueva -> Task.crear (status=TODO, id=null). El
            // repositorio, mockeado, "devuelve" una tarea YA con id (lo que la BD real haría en save).
            TaskRequest request = new TaskRequest("Redactar informe", "desc", Priority.HIGH, 5L, null);
            Task tareaConId = new Task(99L, "Redactar informe", "desc",
                    TaskStatus.TODO, Priority.HIGH, PROYECTO, 5L, null);
            when(repository.save(any(Task.class))).thenReturn(tareaConId);

            Task creada = service.crear(request, PROYECTO);

            assertNotNull(creada.getId());
            assertEquals(99L, creada.getId());
        }

        @Test
        @DisplayName("thenThrow: el mock simula una BD caída — lo que el colaborador real no te da nunca")
        void crear_conBdCaida_propagaLaExcepcion() {
            // thenThrow: con la BD real NO puedes provocar una caída a demanda; el mock sí.
            TaskRequest request = new TaskRequest("Tarea válida", "desc", Priority.MED, 5L, null);
            when(repository.save(any(Task.class)))
                    .thenThrow(new RuntimeException("Conexión a la BD perdida"));

            assertThrows(RuntimeException.class, () -> service.crear(request, PROYECTO));
        }
    }

    @Nested
    @DisplayName("cambiarStatus")
    class CambiarStatus {

        @Test
        void cambiarStatus_conAssignee_guardaDone() {
            // El dato se construye REAL (constructor de rehidratación), con assignee -> SÍ puede pasar a
            // DONE. Solo el repository (colaborador) se mockea.
            Task tareaConAssignee = tarea(1L, "Con responsable", 5L);
            when(repository.findById(1L)).thenReturn(Optional.of(tareaConAssignee));
            when(repository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

            service.cambiarStatus(1L, TaskStatus.DONE);

            // ArgumentCaptor: capturar el Task que VIAJÓ a save. El retorno no basta cuando lo que
            // importa es el OBJETO MUTADO que se persistió.
            ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);
            verify(repository).save(captor.capture());
            assertEquals(TaskStatus.DONE, captor.getValue().getStatus());
        }

        @Test
        void cambiarStatus_idInexistente_lanzaTaskNotFoundException() {
            when(repository.findById(999L)).thenReturn(Optional.empty());

            assertThrows(TaskNotFoundException.class,
                    () -> service.cambiarStatus(999L, TaskStatus.DONE));
            // No se llegó a guardar nada.
            verify(repository, never()).save(any(Task.class));
        }

        @Test
        void cambiarStatus_sinAssignee_lanzaTaskStateExceptionYNoGuarda() {
            // Sin assignee, setStatus(DONE) lanza la checked; cambiarStatus la TRADUCE a TaskStateException.
            // La traducción, probada EN AISLAMIENTO (sin HTTP, sin BD).
            Task sinAssignee = tarea(2L, "Sin responsable", null);
            when(repository.findById(2L)).thenReturn(Optional.of(sinAssignee));

            assertThrows(TaskStateException.class,
                    () -> service.cambiarStatus(2L, TaskStatus.DONE));
            // El never() es el assert más valioso del bloque: la regla PROHIBIÓ persistir.
            verify(repository, never()).save(any(Task.class));
        }
    }

    @Nested
    @DisplayName("vencidas")
    class Vencidas {

        @Test
        void vencidas_devuelveSoloLasVencidasEnOrdenDeFecha() {
            LocalDate hoy = LocalDate.now();
            Task vencidaPrimero = tarea(1L, "Más antigua", TaskStatus.IN_PROGRESS, hoy.minusDays(3));
            Task vencidaDespues = tarea(2L, "Más reciente", TaskStatus.TODO, hoy.minusDays(1));
            Task terminada = tarea(3L, "Terminada", TaskStatus.DONE, hoy.minusDays(5));
            Task sinFecha = tarea(4L, "Sin fecha", TaskStatus.TODO, null);
            Task futura = tarea(5L, "Futura", TaskStatus.TODO, hoy.plusDays(1));
            when(repository.findAll()).thenReturn(
                    List.of(vencidaDespues, terminada, sinFecha, futura, vencidaPrimero));

            List<Task> resultado = service.vencidas();

            assertEquals(List.of(1L, 2L), resultado.stream()
                    .map(Task::getId)
                    .collect(Collectors.toList()));
        }
    }

    @Nested
    @DisplayName("sinResponsable")
    class SinResponsable {

        @Test
        void sinResponsable_filtraYOrdenaPorFechaConNulosAlFinal() {
            LocalDate hoy = LocalDate.now();
            Task sinResponsableEnDiezDias = tarea(1L, "En diez días", TaskStatus.TODO, null, hoy.plusDays(10));
            Task conResponsable = tarea(2L, "Asignada", TaskStatus.IN_PROGRESS, 5L, hoy.plusDays(1));
            Task sinResponsableSinFecha = tarea(3L, "Sin fecha", TaskStatus.TODO, null, null);
            Task sinResponsableEnDosDias = tarea(4L, "En dos días", TaskStatus.TODO, null, hoy.plusDays(2));
            when(repository.findAll()).thenReturn(List.of(
                    sinResponsableEnDiezDias, conResponsable, sinResponsableSinFecha, sinResponsableEnDosDias));

            List<Task> resultado = service.sinResponsable();

            assertEquals(List.of(4L, 1L, 3L), resultado.stream()
                    .map(Task::getId)
                    .toList());
        }

        @Test
        void sinResponsable_sinTareasSinResponsable_devuelveListaVacia() {
            when(repository.findAll()).thenReturn(List.of(
                    tarea(1L, "Asignada", TaskStatus.TODO, 5L, LocalDate.now().plusDays(1))));

            assertEquals(List.of(), service.sinResponsable());
        }
    }

    @Nested
    @DisplayName("eliminar")
    class Eliminar {

        @Test
        void eliminar_existente_llamaDeleteById() {
            Task existente = tarea(1L, "Borrable", 5L);
            when(repository.findById(1L)).thenReturn(Optional.of(existente));

            service.eliminar(1L);

            // verify sobre una operación MUDA (void): el estado no lo delata, la interacción sí.
            verify(repository).deleteById(1L);
        }

        @Test
        void eliminar_inexistente_lanzaTaskNotFoundExceptionYNoBorra() {
            when(repository.findById(999L)).thenReturn(Optional.empty());

            assertThrows(TaskNotFoundException.class, () -> service.eliminar(999L));
            // never() + anyLong(): NO se borró nada. (Regla "todos matchers o ninguno": aquí anyLong()).
            verify(repository, never()).deleteById(anyLong());
        }
    }

    /** Fabrica una Task de rehidratación REAL (dato, no mock). assigneeId null = sin responsable. */
    private Task tarea(Long id, String title, Long assigneeId) {
        try {
            return new Task(id, title, "desc", TaskStatus.TODO, Priority.MED, PROYECTO, assigneeId, null);
        } catch (TaskValidationException e) {
            throw new IllegalStateException("dato de prueba inválido", e);
        }
    }

    private Task tarea(Long id, String title, TaskStatus status, LocalDate dueDate) {
        try {
            return new Task(id, title, "desc", status, Priority.MED, PROYECTO, 5L, dueDate);
        } catch (TaskValidationException e) {
            throw new IllegalStateException("dato de prueba inválido", e);
        }
    }

    private Task tarea(Long id, String title, TaskStatus status, Long assigneeId, LocalDate dueDate) {
        try {
            return new Task(id, title, "desc", status, Priority.MED, PROYECTO, assigneeId, dueDate);
        } catch (TaskValidationException e) {
            throw new IllegalStateException("dato de prueba inválido", e);
        }
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>15s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\src\\test\\java\\com\\taskflow\\slice\\TaskControllerTest.java.**

`C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\slice\TaskControllerTest.java`

<details>
<summary>200 lines</summary>

```
package com.taskflow.slice;

import com.taskflow.controller.TaskController;
import com.taskflow.exception.TaskNotFoundException;
import com.taskflow.exception.TaskStateException;
import com.taskflow.exception.TaskValidationException;
import com.taskflow.model.Priority;
import com.taskflow.model.Project;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.security.JwtAuthenticationFilter;
import com.taskflow.service.ProjectService;
import com.taskflow.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.matchesPattern;
import static org.hamcrest.Matchers.nullValue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * TaskControllerTest — SLICE web. El CRUD no necesita un @SpringBootTest lento: le basta
 * @WebMvcTest. Aquí NO se levanta JPA, ni el seeder, ni la seguridad real: solo la
 * capa web (controller + advice + Jackson + validación). El service es un @MockitoBean.
 *
 * Las 3 anotaciones CLAVE del slice:
 *   1. @WebMvcTest(TaskController.class) -> levanta SOLO la capa web de este controller.
 *   2. @MockitoBean del/los service(s) -> el colaborador ausente, programado con when(...).
 *   3. @AutoConfigureMockMvc(addFilters = false) -> la seguridad NO se prueba en el slice: se prueba
 *      donde vive, en integration/. Sin esto, el slice aplica la seguridad default de Boot y TODO da 401.
 *
 * Tropiezo típico: el slice ESCANEA los Filter @Component, y JwtAuthenticationFilter arrastra
 * JwtService/JpaUserDetailsService al contexto -> "No qualifying bean of type 'JwtService'". Solución:
 * @MockitoBean JwtAuthenticationFilter (se mockea el filtro para que el slice no cargue sus dependencias).
 *
 * @Mock vs @MockitoBean: aquí HAY contexto Spring -> @MockitoBean (sustituye un bean). En
 * unit/ NO hay Spring -> @Mock. Regla mecánica: ¿la clase tiene una anotación @...Test de Spring? -> bean.
 *
 * Aquí no hay token: ningún filtro lo exige (addFilters = false).
 */
@WebMvcTest(TaskController.class)
@AutoConfigureMockMvc(addFilters = false)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService taskService;

    @MockitoBean
    private ProjectService projectService;   // TaskController también inyecta ProjectService (cableo Task<->Project)

    // Sin esto: el slice intenta construir el Filter @Component real -> No qualifying bean 'JwtService'.
    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    // ==================== GET (contra el stub del service, no una semilla) ====================

    @Test
    void getTasks_sinFiltro_retorna200YLista() throws Exception {
        when(taskService.listar()).thenReturn(List.of(
                tarea(1L, "Primera", TaskStatus.TODO),
                tarea(2L, "Segunda", TaskStatus.IN_PROGRESS)));

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].title").value("Primera"));
    }

    @Test
    void getOverdueTasks_retorna200ConUnaTarea() throws Exception {
        when(taskService.vencidas()).thenReturn(List.of(
                tarea(1L, "Tarea vencida", TaskStatus.IN_PROGRESS)));

        mockMvc.perform(get("/tasks/overdue"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Tarea vencida"));
    }

    @Test
    void getUnassignedTasks_retorna200ConIdYAssigneeNulo() throws Exception {
        when(taskService.sinResponsable()).thenReturn(List.of(
                tareaSinResponsable(4L, "Sin responsable")));

        mockMvc.perform(get("/tasks/unassigned"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(4))
                .andExpect(jsonPath("$[0].assigneeId").value(nullValue()));
    }

    @Test
    void getTaskPorId_existente_retorna200ConElTitulo() throws Exception {
        when(taskService.buscarPorId(1L)).thenReturn(Optional.of(tarea(1L, "Diseñar esquema de BD", TaskStatus.TODO)));

        mockMvc.perform(get("/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Diseñar esquema de BD"))
                .andExpect(jsonPath("$.projectId").value(1));
    }

    @Test
    void getTaskPorId_inexistente_retorna404() throws Exception {
        // El service dice "no está" (Optional vacío); el controller lanza -> el advice (SÍ vive en el slice) responde 404.
        when(taskService.buscarPorId(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/tasks/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    // ==================== Escritura (la validación y el advice SÍ viven en el slice) ====================

    @Test
    void postTask_valida_devuelve201ConLocation() throws Exception {
        when(projectService.buscarPorId(1L)).thenReturn(Optional.of(new Project(1L, "P", "d", 1L, null)));
        when(taskService.crear(any(), eq(1L)))
                .thenReturn(tareaCon(10L, "Redactar el informe trimestral", TaskStatus.TODO, 1L));

        String body = """
                {
                  "title": "Redactar el informe trimestral",
                  "description": "Con las métricas del quarter",
                  "priority": "HIGH",
                  "assigneeId": 1,
                  "dueDate": "2099-12-31"
                }
                """;

        mockMvc.perform(post("/projects/1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", matchesPattern(".*/tasks/\\d+")))
                .andExpect(jsonPath("$.title").value("Redactar el informe trimestral"))
                .andExpect(jsonPath("$.status").value("TODO"));
    }

    /**
     * Frontera de la API, ESPEJO del parametrizado de dominio (TaskValidationTest): títulos que
     * violan @NotBlank/@Size -> 400. La validación de forma vive en el slice; ni siquiera se llama al
     * service. 0 -> vacío; 1,2 -> cortos; 121 -> largo.
     */
    @ParameterizedTest(name = "título de longitud {0} → 400")
    @ValueSource(ints = {0, 1, 2, 121})
    void postTask_tituloInvalido_devuelve400(int longitud) throws Exception {
        String titulo = "a".repeat(longitud);
        String body = """
                { "title": "%s", "priority": "LOW" }
                """.formatted(titulo);

        mockMvc.perform(post("/projects/1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    void patchStatus_sinAssignee_devuelve422() throws Exception {
        // El service (mockeado) traduce la regla a TaskStateException; el advice la mapea a 422.
        when(taskService.cambiarStatus(6L, TaskStatus.DONE))
                .thenThrow(new TaskStateException("No se puede marcar DONE sin responsable."));

        mockMvc.perform(patch("/tasks/6/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"status\": \"DONE\" }"))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.status").value(422));
    }

    @Test
    void deleteTask_inexistente_devuelve404() throws Exception {
        // eliminar es void -> doThrow(...).when(...) para simular el "no existe".
        doThrow(new TaskNotFoundException(999L)).when(taskService).eliminar(999L);

        mockMvc.perform(delete("/tasks/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    // ---- helpers de datos (reales, no mocks) ----

    private Task tarea(Long id, String title, TaskStatus status) {
        return tareaCon(id, title, status, 1L);
    }

    private Task tareaCon(Long id, String title, TaskStatus status, Long projectId) {
        try {
            return new Task(id, title, "desc", status, Priority.MED, projectId, 1L, null);
        } catch (TaskValidationException e) {
            throw new IllegalStateException("dato de prueba inválido", e);
        }
    }

    private Task tareaConFecha(Long id, String title, TaskStatus status, LocalDate dueDate) {
        try {
            return new Task(id, title, "desc", status, Priority.MED, 1L, 1L, dueDate);
        } catch (TaskValidationException e) {
            throw new IllegalStateException("dato de prueba inválido", e);
        }
    }

    private Task tareaSinResponsable(Long id, String title) {
        try {
            return new Task(id, title, "desc", TaskStatus.TODO, Priority.MED, 1L, null, null);
        } catch (TaskValidationException e) {
            throw new IllegalStateException("dato de prueba inválido", e);
        }
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>21s</sub>

### `github-mcp-server-issue_read`

<details>
<summary>Arguments</summary>

```json
{
  "method": "get_comments",
  "owner": "CameliaK",
  "repo": "taskflow-copilot-cameliak",
  "issue_number": 1,
  "perPage": 100,
  "page": 1
}
```

</details>

```
{"comments":[],"method":"get_comments"}

[cost: 2% used · $0.29 left]
```


---

<sub>20s</sub>

### `powershell`

**Inspecciona cambios de la rama y del worktree**

<details>
<summary>Arguments</summary>

```json
{
  "command": "git --no-pager diff main...HEAD -- specs/overdue.md specs/unassigned.md src/main/java/com/taskflow/service/TaskService.java src/main/java/com/taskflow/controller/TaskController.java src/test/java/com/taskflow/unit/TaskServiceTest.java src/test/java/com/taskflow/slice/TaskControllerTest.java; git --no-pager diff --",
  "description": "Inspecciona cambios de la rama y del worktree"
}
```

</details>

<details>
<summary>315 lines</summary>

```diff
diff --git a/specs/overdue.md b/specs/overdue.md
new file mode 100644
index 0000000..923a655
--- /dev/null
+++ b/specs/overdue.md
@@ -0,0 +1,42 @@
+# Especificación — `GET /tasks/overdue`
+
+## Qué
+
+Un endpoint que lista las tareas vencidas de todos los proyectos, para ver de un vistazo qué se
+atrasó sin revisar proyecto por proyecto.
+
+## Reglas
+
+1. Una tarea está vencida si `Task.estaVencida()` devuelve `true` (ya existe: tiene `dueDate`, la
+   fecha ya pasó y el estado no es `DONE`). No reimplementes la regla: úsala.
+2. Orden: por `dueDate` ascendente (la más vencida primero). Usa el comparador que ya existe,
+   `TaskOrders.POR_FECHA`.
+3. Respuesta: `200` con una lista de `TaskResponse` (el mismo DTO que `GET /tasks`, vía
+   `TaskMapper.aResponse`). Si no hay vencidas, `200` con `[]`.
+4. Seguridad: igual que el resto de `/tasks` (sin token → `401`). No cambies `SecurityConfig`.
+
+## Dónde
+
+- Método nuevo en `TaskService`: `public List<Task> vencidas()`.
+- Endpoint nuevo en `TaskController`: `@GetMapping("/tasks/overdue")`. Ojo: tiene que declararse de
+  forma que no lo capture `GET /tasks/{id}` (hoy `GET /tasks/overdue` responde `400` con «El
+  parámetro 'id' tiene un valor ilegible»).
+
+## Tests que deben existir al terminar
+
+- Unit en `TaskServiceTest`: devuelve solo vencidas y en orden; una tarea `DONE` con fecha pasada NO
+  aparece; una sin `dueDate` NO aparece.
+- Slice en `TaskControllerTest`: `GET /tasks/overdue` responde `200` y el JSON trae las tareas en orden.
+
+## Resultado esperado con la semilla
+
+Con la app arrancada con el perfil `h2`, `GET /tasks/overdue` devuelve una sola tarea: la `7`
+(«Corregir bug de fechas», `IN_PROGRESS`, vencida ayer). Las tareas `2` y `8` también tienen fecha
+pasada, pero están `DONE`.
+
+## Restricciones
+
+- No modifiques ningún test existente.
+- No toques archivos fuera de `TaskService.java`, `TaskController.java`, `TaskServiceTest.java` y
+  `TaskControllerTest.java`.
+- Al terminar, `mvn -q test` tiene que pasar completo.
diff --git a/specs/unassigned.md b/specs/unassigned.md
new file mode 100644
index 0000000..c92987a
--- /dev/null
+++ b/specs/unassigned.md
@@ -0,0 +1,50 @@
+# Especificación — `GET /tasks/unassigned`
+
+## Qué
+
+Un endpoint que lista las tareas sin responsable de todos los proyectos, para repartirlas.
+
+## Reglas
+
+1. Una tarea está sin responsable si `assigneeId` es `null`. La regla ya existe como predicado:
+   `ReportService.SIN_ASIGNAR`. Úsalo; no escribas otra vez `t.getAssigneeId() == null`.
+2. Entran tareas en cualquier estado (`TODO`, `IN_PROGRESS` o `DONE`): la regla es solo el responsable.
+3. Orden: por `dueDate` ascendente, con las que no tienen fecha al final. Es exactamente
+   `TaskOrders.POR_FECHA`: úsalo.
+4. Respuesta: `200` con una lista de `TaskResponse` (vía `TaskMapper.aResponse`). Si no hay tareas sin
+   responsable, `200` con `[]`.
+5. Seguridad: igual que el resto de `/tasks` (sin token → `401`). No cambies `SecurityConfig`.
+
+## Dónde
+
+- Método nuevo en `TaskService`: `public List<Task> sinResponsable()`. No lo confundas con
+  `ReportService.sinAsignar()`, que devuelve un conteo (`long`) y no se toca.
+- Endpoint nuevo en `TaskController`: `@GetMapping("/tasks/unassigned")`, junto a `GET /tasks/overdue`.
+  Spring elige la ruta literal `/tasks/unassigned` antes que la plantilla `/tasks/{id}` sin importar
+  en qué orden estén declarados los métodos: **no escribas comentarios sobre el orden de declaración**.
+
+## Tests que deben existir al terminar
+
+- Unit en `TaskServiceTest`, dentro de un `@Nested` llamado `SinResponsable`:
+  - con el repositorio devolviendo, **en este orden**, una tarea sin responsable con fecha en 10 días,
+    una con responsable, una sin responsable sin fecha y una sin responsable con fecha en 2 días,
+    `sinResponsable()` devuelve exactamente las tres sin responsable en el orden: la de 2 días, la de
+    10 días y la sin fecha. Compara los ids en orden (`assertEquals(List.of(...), ids)`).
+    Este test tiene que **fallar** si alguien quita el `.sorted(...)` del servicio.
+  - con el repositorio devolviendo solo tareas con responsable, devuelve una lista vacía.
+- Slice en `TaskControllerTest`: `GET /tasks/unassigned` responde `200` y el JSON trae el `id` y el
+  `assigneeId` (`null`) de lo que devuelve `taskService.sinResponsable()`. **No pruebes el orden en el
+  slice**: ahí la lista la inventa el mock, así que el orden solo se prueba en el unit.
+
+## Resultado esperado con la semilla
+
+Con la app arrancada con el perfil `h2`, `GET /tasks/unassigned` devuelve dos tareas, en este orden:
+la `4` («Escribir tests MockMvc», vence en 7 días) y la `6` («Publicar en la tienda», vence en 10 días).
+
+## Restricciones
+
+- No modifiques ningún test existente.
+- No toques archivos fuera de `TaskService.java`, `TaskController.java`, `TaskServiceTest.java` y
+  `TaskControllerTest.java`.
+- No escribas comentarios que afirmen algo que no verificaste.
+- Al terminar, `mvn -q test` tiene que pasar completo.
diff --git a/src/main/java/com/taskflow/controller/TaskController.java b/src/main/java/com/taskflow/controller/TaskController.java
index 142d6d7..f67f185 100644
--- a/src/main/java/com/taskflow/controller/TaskController.java
+++ b/src/main/java/com/taskflow/controller/TaskController.java
@@ -72,6 +72,22 @@ public class TaskController {
         return tareas.stream().map(TaskMapper::aResponse).toList();
     }
 
+    /** GET /tasks/overdue — tareas vencidas, ordenadas por fecha límite ascendente. */
+    @Operation(summary = "Lista las tareas vencidas",
+            description = "Devuelve las tareas vencidas de todos los proyectos, primero la más antigua.")
+    @GetMapping("/tasks/overdue")
+    public List<TaskResponse> getOverdueTasks() {
+        return taskService.vencidas().stream().map(TaskMapper::aResponse).toList();
+    }
+
+    /** GET /tasks/unassigned — tareas sin responsable, ordenadas por fecha límite. */
+    @Operation(summary = "Lista las tareas sin responsable",
+            description = "Devuelve las tareas sin responsable de todos los proyectos, ordenadas por fecha límite.")
+    @GetMapping("/tasks/unassigned")
+    public List<TaskResponse> getUnassignedTasks() {
+        return taskService.sinResponsable().stream().map(TaskMapper::aResponse).toList();
+    }
+
     /** GET /tasks/{id} — 200 con TaskResponse, o 404 uniforme (orElseThrow -> advice). */
     @Operation(summary = "Obtiene una tarea por id",
             description = "200 con el TaskResponse; 404 uniforme si el id no existe.")
diff --git a/src/main/java/com/taskflow/service/TaskService.java b/src/main/java/com/taskflow/service/TaskService.java
index 88cbdfc..433917f 100644
--- a/src/main/java/com/taskflow/service/TaskService.java
+++ b/src/main/java/com/taskflow/service/TaskService.java
@@ -104,6 +104,22 @@ public class TaskService {
                 .toList();
     }
 
+    /** Lista las tareas vencidas, primero las que llevan más tiempo vencidas. */
+    public List<Task> vencidas() {
+        return repository.findAll().stream()
+                .filter(Task::estaVencida)
+                .sorted(TaskOrders.POR_FECHA)
+                .toList();
+    }
+
+    /** Lista las tareas sin responsable, ordenadas por fecha límite ascendente. */
+    public List<Task> sinResponsable() {
+        return repository.findAll().stream()
+                .filter(ReportService.SIN_ASIGNAR)
+                .sorted(TaskOrders.POR_FECHA)
+                .toList();
+    }
+
     /** Filtra las tareas por estado (?status=). '==' entre enums es seguro. */
     public List<Task> porEstado(TaskStatus status) {
         return repository.findAll().stream()
diff --git a/src/test/java/com/taskflow/slice/TaskControllerTest.java b/src/test/java/com/taskflow/slice/TaskControllerTest.java
index 8ed8d12..88fb98b 100644
--- a/src/test/java/com/taskflow/slice/TaskControllerTest.java
+++ b/src/test/java/com/taskflow/slice/TaskControllerTest.java
@@ -21,10 +21,12 @@ import org.springframework.http.MediaType;
 import org.springframework.test.context.bean.override.mockito.MockitoBean;
 import org.springframework.test.web.servlet.MockMvc;
 
+import java.time.LocalDate;
 import java.util.List;
 import java.util.Optional;
 
 import static org.hamcrest.Matchers.matchesPattern;
+import static org.hamcrest.Matchers.nullValue;
 import static org.mockito.ArgumentMatchers.any;
 import static org.mockito.ArgumentMatchers.eq;
 import static org.mockito.Mockito.doThrow;
@@ -88,6 +90,28 @@ class TaskControllerTest {
                 .andExpect(jsonPath("$[0].title").value("Primera"));
     }
 
+    @Test
+    void getOverdueTasks_retorna200ConUnaTarea() throws Exception {
+        when(taskService.vencidas()).thenReturn(List.of(
+                tarea(1L, "Tarea vencida", TaskStatus.IN_PROGRESS)));
+
+        mockMvc.perform(get("/tasks/overdue"))
+                .andExpect(status().isOk())
+                .andExpect(jsonPath("$[0].id").value(1))
+                .andExpect(jsonPath("$[0].title").value("Tarea vencida"));
+    }
+
+    @Test
+    void getUnassignedTasks_retorna200ConIdYAssigneeNulo() throws Exception {
+        when(taskService.sinResponsable()).thenReturn(List.of(
+                tareaSinResponsable(4L, "Sin responsable")));
+
+        mockMvc.perform(get("/tasks/unassigned"))
+                .andExpect(status().isOk())
+                .andExpect(jsonPath("$[0].id").value(4))
+                .andExpect(jsonPath("$[0].assigneeId").value(nullValue()));
+    }
+
     @Test
     void getTaskPorId_existente_retorna200ConElTitulo() throws Exception {
         when(taskService.buscarPorId(1L)).thenReturn(Optional.of(tarea(1L, "Diseñar esquema de BD", TaskStatus.TODO)));
@@ -190,4 +214,20 @@ class TaskControllerTest {
             throw new IllegalStateException("dato de prueba inválido", e);
         }
     }
+
+    private Task tareaConFecha(Long id, String title, TaskStatus status, LocalDate dueDate) {
+        try {
+            return new Task(id, title, "desc", status, Priority.MED, 1L, 1L, dueDate);
+        } catch (TaskValidationException e) {
+            throw new IllegalStateException("dato de prueba inválido", e);
+        }
+    }
+
+    private Task tareaSinResponsable(Long id, String title) {
+        try {
+            return new Task(id, title, "desc", TaskStatus.TODO, Priority.MED, 1L, null, null);
+        } catch (TaskValidationException e) {
+            throw new IllegalStateException("dato de prueba inválido", e);
+        }
+    }
 }
diff --git a/src/test/java/com/taskflow/unit/TaskServiceTest.java b/src/test/java/com/taskflow/unit/TaskServiceTest.java
index 582b6e9..c46fffb 100644
--- a/src/test/java/com/taskflow/unit/TaskServiceTest.java
+++ b/src/test/java/com/taskflow/unit/TaskServiceTest.java
@@ -17,7 +17,10 @@ import org.mockito.InjectMocks;
 import org.mockito.Mock;
 import org.mockito.junit.jupiter.MockitoExtension;
 
+import java.time.LocalDate;
+import java.util.List;
 import java.util.Optional;
+import java.util.stream.Collectors;
 
 import static org.junit.jupiter.api.Assertions.assertEquals;
 import static org.junit.jupiter.api.Assertions.assertNotNull;
@@ -130,6 +133,59 @@ class TaskServiceTest {
         }
     }
 
+    @Nested
+    @DisplayName("vencidas")
+    class Vencidas {
+
+        @Test
+        void vencidas_devuelveSoloLasVencidasEnOrdenDeFecha() {
+            LocalDate hoy = LocalDate.now();
+            Task vencidaPrimero = tarea(1L, "Más antigua", TaskStatus.IN_PROGRESS, hoy.minusDays(3));
+            Task vencidaDespues = tarea(2L, "Más reciente", TaskStatus.TODO, hoy.minusDays(1));
+            Task terminada = tarea(3L, "Terminada", TaskStatus.DONE, hoy.minusDays(5));
+            Task sinFecha = tarea(4L, "Sin fecha", TaskStatus.TODO, null);
+            Task futura = tarea(5L, "Futura", TaskStatus.TODO, hoy.plusDays(1));
+            when(repository.findAll()).thenReturn(
+                    List.of(vencidaDespues, terminada, sinFecha, futura, vencidaPrimero));
+
+            List<Task> resultado = service.vencidas();
+
+            assertEquals(List.of(1L, 2L), resultado.stream()
+                    .map(Task::getId)
+                    .collect(Collectors.toList()));
+        }
+    }
+
+    @Nested
+    @DisplayName("sinResponsable")
+    class SinResponsable {
+
+        @Test
+        void sinResponsable_filtraYOrdenaPorFechaConNulosAlFinal() {
+            LocalDate hoy = LocalDate.now();
+            Task sinResponsableEnDiezDias = tarea(1L, "En diez días", TaskStatus.TODO, null, hoy.plusDays(10));
+            Task conResponsable = tarea(2L, "Asignada", TaskStatus.IN_PROGRESS, 5L, hoy.plusDays(1));
+            Task sinResponsableSinFecha = tarea(3L, "Sin fecha", TaskStatus.TODO, null, null);
+            Task sinResponsableEnDosDias = tarea(4L, "En dos días", TaskStatus.TODO, null, hoy.plusDays(2));
+            when(repository.findAll()).thenReturn(List.of(
+                    sinResponsableEnDiezDias, conResponsable, sinResponsableSinFecha, sinResponsableEnDosDias));
+
+            List<Task> resultado = service.sinResponsable();
+
+            assertEquals(List.of(4L, 1L, 3L), resultado.stream()
+                    .map(Task::getId)
+                    .toList());
+        }
+
+        @Test
+        void sinResponsable_sinTareasSinResponsable_devuelveListaVacia() {
+            when(repository.findAll()).thenReturn(List.of(
+                    tarea(1L, "Asignada", TaskStatus.TODO, 5L, LocalDate.now().plusDays(1))));
+
+            assertEquals(List.of(), service.sinResponsable());
+        }
+    }
+
     @Nested
     @DisplayName("eliminar")
     class Eliminar {
@@ -163,4 +219,20 @@ class TaskServiceTest {
             throw new IllegalStateException("dato de prueba inválido", e);
         }
     }
+
+    private Task tarea(Long id, String title, TaskStatus status, LocalDate dueDate) {
+        try {
+            return new Task(id, title, "desc", status, Priority.MED, PROYECTO, 5L, dueDate);
+        } catch (TaskValidationException e) {
+            throw new IllegalStateException("dato de prueba inválido", e);
+        }
+    }
+
+    private Task tarea(Long id, String title, TaskStatus status, Long assigneeId, LocalDate dueDate) {
+        try {
+            return new Task(id, title, "desc", status, Priority.MED, PROYECTO, assigneeId, dueDate);
+        } catch (TaskValidationException e) {
+            throw new IllegalStateException("dato de prueba inválido", e);
+        }
+    }
 }
<shellId: 1 completed with exit code 0>

[cost: 2% used · $0.29 left]
```

</details>


---

<sub>26s</sub>

### Copilot

No aparecen comentarios en las consultas de revisión ni en la conversación del PR; verificaré el endpoint de GitHub y luego ajustaré el texto solicitado sin modificar pruebas existentes.

---

<sub>26s</sub>

### `powershell` — Failed

**Confirma revisiones y comentarios del PR**

<details>
<summary>Arguments</summary>

```json
{
  "command": "gh pr view 1 --repo CameliaK/taskflow-copilot-cameliak --json reviews,comments,latestReviews",
  "description": "Confirma revisiones y comentarios del PR"
}
```

</details>

```
Permission denied because no interactive user response was available. Retry in an interactive session so the user can approve it, or try an alternative that does not require this permission.
```


---

<sub>26s</sub>

### `powershell` — Failed

**Consulta las APIs de revisiones y comentarios**

<details>
<summary>Arguments</summary>

```json
{
  "command": "gh api repos/CameliaK/taskflow-copilot-cameliak/pulls/1/reviews --paginate; gh api repos/CameliaK/taskflow-copilot-cameliak/pulls/1/comments --paginate; gh api repos/CameliaK/taskflow-copilot-cameliak/issues/1/comments --paginate",
  "description": "Consulta las APIs de revisiones y comentarios"
}
```

</details>

```
Permission denied because no interactive user response was available. Retry in an interactive session so the user can approve it, or try an alternative that does not require this permission.
```


---

<sub>29s</sub>

### `apply_patch`

<details>
<summary>Arguments</summary>

```json
"*** Begin Patch\n*** Update File: specs/overdue.md\n@@\n-- Slice en `TaskControllerTest`: `GET /tasks/overdue` responde `200` y el JSON trae las tareas en orden.\n+- Slice en `TaskControllerTest`: `GET /tasks/overdue` responde `200` y el JSON trae el id y el title de las tareas que devuelve el servicio (el orden se prueba en el unit).\n*** End Patch\n"
```

</details>

```
Modified 1 file(s): C:\Users\kirbi\taskflow-copilot-cameliak\specs\overdue.md

[cost: 3% used · $0.29 left]
```


---

<sub>50s</sub>

### `powershell`

**Ejecuta la suite normal de Maven**

<details>
<summary>Arguments</summary>

```json
{
  "command": "mvn -q test",
  "description": "Ejecuta la suite normal de Maven",
  "initial_wait": 180
}
```

</details>

<details>
<summary>7 lines</summary>

```
Output too large to read at once (28.6 KB). Saved to: C:\Users\kirbi\AppData\Local\Temp\1796673469271-copilot-tool-output-13832-8577c21f-aacc-46d5-a561-54d1b74c27bd.txt
Consider using tools like rg (for searching), head/tail (for viewing start/end), view with view_range (for specific sections), or jq (for JSON) to examine portions of the output.

Preview (first 500 chars):
13:57:36.690 [main] INFO org.springframework.test.context.support.AnnotationConfigContextLoaderUtils -- Could not detect default configuration classes for test class [com.taskflow.integration.AuthControllerTest]: AuthControllerTest does not declare any static, non-private, non-final, nested classes annotated with @Configuration.
13:57:36.963 [main] INFO org.springframework.boot.test.context.SpringBootTestContextBootstrapper -- Found @SpringBootConfiguration com.taskflow.TaskflowApiApplication fo
<shellId: 4 completed with exit code 0>

[cost: 3% used · $0.29 left]
```

</details>


---

<sub>32s</sub>

### `powershell`

**Verifica el cambio permitido y el estado del repositorio**

<details>
<summary>Arguments</summary>

```json
{
  "command": "git status --short; git --no-pager diff -- specs/overdue.md; git --no-pager diff --check",
  "description": "Verifica el cambio permitido y el estado del repositorio"
}
```

</details>

<details>
<summary>14 lines</summary>

```diff
 M specs/overdue.md
?? evidencia/dia2/
diff --git a/specs/overdue.md b/specs/overdue.md
index 923a655..a806148 100644
--- a/specs/overdue.md
+++ b/specs/overdue.md
@@ -26,7 +26,7 @@ atrasó sin revisar proyecto por proyecto.
 
 - Unit en `TaskServiceTest`: devuelve solo vencidas y en orden; una tarea `DONE` con fecha pasada NO
   aparece; una sin `dueDate` NO aparece.
-- Slice en `TaskControllerTest`: `GET /tasks/overdue` responde `200` y el JSON trae las tareas en orden.
+- Slice en `TaskControllerTest`: `GET /tasks/overdue` responde `200` y el JSON trae el id y el title de las tareas que devuelve el servicio (el orden se prueba en el unit).
 
 ## Resultado esperado con la semilla
<shellId: 5 completed with exit code 0>

[cost: 3% used · $0.29 left]
```

</details>


---

<sub>57s</sub>

### Copilot

Actualicé en `specs/overdue.md` el texto solicitado. `mvn -q test` pasó; no modifiqué pruebas ni archivos fuera de lo permitido.

No encontré comentarios de revisión de Copilot: las consultas de hilos, revisiones y comentarios del PR devolvieron cero. Por eso no hubo comentarios de revisión que aplicar o descartar; la edición del texto fue tu instrucción directa. Dejé intacta la carpeta no rastreada `evidencia/dia2/`.

---

<sub>Generated by [GitHub Copilot CLI](https://github.com/features/copilot/cli)</sub>
