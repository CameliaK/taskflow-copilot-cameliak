# Copilot CLI Session

> [!NOTE]
> - **Session ID:** `f02b360e-393c-4716-b4e9-3689ba876db4`  
> - **Started:** 7/12/2026, 2:30:02 p.m.  
> - **Duration:** 44s  
> - **Exported:** 7/12/2026, 2:30:47 p.m.  

---

<sub>2s</sub>

### User

Lee specs/summary.md, la seccion Casos sin test de evidencia/dia4/revision.md y los tests de GET /projects/{id}/summary. Escribe los tests que falten y corre mvn -q test.

---

<sub>3s</sub>

### `skill`

**crear-endpoint-taskflow**

<details>
<summary>Arguments</summary>

```json
{
  "skill": "crear-endpoint-taskflow"
}
```

</details>

```
Skill "crear-endpoint-taskflow" loaded successfully. Follow the instructions in the skill context.

[cost: 0% used · $0.30 left]
```


---

<sub>5s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\specs\\summary.md.**

`C:\Users\kirbi\taskflow-copilot-cameliak\specs\summary.md`

<details>
<summary>53 lines</summary>

````
## Qué se pide

Un endpoint nuevo, `GET /projects/{id}/summary`, que resume un proyecto: **cuántas tareas tiene en
cada estado y cuántas están vencidas**. Sirve para pintar un tablero sin descargar todas las tareas del
proyecto. Pide el token de `POST /auth/login`, como todo lo que no es público.

## Respuesta 200

```json
{
  "projectId": 2,
  "projectName": "App Móvil",
  "totalTasks": 4,
  "byStatus": { "TODO": 1, "IN_PROGRESS": 2, "DONE": 1 },
  "overdue": 1
}
```

| Campo | Tipo | Qué es |
|---|---|---|
| `projectId` | número | el `id` del proyecto pedido |
| `projectName` | texto | el `name` del proyecto |
| `totalTasks` | número | cuántas tareas tiene el proyecto |
| `byStatus` | objeto | una clave por cada valor de `TaskStatus` (`TODO`, `IN_PROGRESS`, `DONE`), **siempre las tres**, aunque valgan 0 |
| `overdue` | número | cuántas tareas del proyecto cumplen `Task.estaVencida()` |

## Reglas

1. **Vencida** es exactamente lo que ya dice `Task.estaVencida()`: tiene fecha límite, la fecha ya pasó y
   el estado no es `DONE`. Se reutiliza ese método; no se reescribe la regla en el servicio.
2. Un proyecto **sin tareas** responde 200 con `totalTasks` 0, las tres claves de `byStatus` en 0 y `overdue` 0.
3. Un proyecto **que no existe** responde **404** con el `ErrorResponse` uniforme de siempre
   (`ProjectNotFoundException`, igual que `GET /projects/{id}`).
4. **Sin token** responde **401**, como todo lo que no es público.
5. Cualquier usuario autenticado puede pedir el resumen de cualquier proyecto (igual que `GET /projects/{id}/tasks`).

## Resultado esperado con la semilla del perfil `h2`

| Petición | `totalTasks` | `byStatus` | `overdue` |
|---|---|---|---|
| `GET /projects/1/summary` | 5 | `TODO` 3 · `IN_PROGRESS` 1 · `DONE` 1 | 0 (la tarea 2 tiene fecha pasada, pero está `DONE`) |
| `GET /projects/2/summary` | 4 | `TODO` 1 · `IN_PROGRESS` 2 · `DONE` 1 | 1 (la tarea 7) |
| `GET /projects/3/summary` | 0 | `TODO` 0 · `IN_PROGRESS` 0 · `DONE` 0 | 0 |
| `GET /projects/99/summary` | — | — | 404 |

Si antes de probar creaste tareas en un proyecto (por la UI o con el servidor MCP), `totalTasks` y
`TODO` de ese proyecto suben en la misma cantidad. Al reiniciar la app con el perfil `h2` vuelven a
ser los de la tabla.

## Cómo se construye (convenciones de TaskFlow)

- DTO de salida: un `record` en `com.taskflow.dto`, `ProjectSummaryResponse`.
- La lógica de conteo va en el servicio (`ProjectService`), no en el controller.
- El controller solo traduce HTTP: busca el proyecto (404 si no existe) y delega.
- Tests:
  - **unit** del servicio con Mockito: un proyecto con tareas en los tres estados y una vencida; un proyecto sin tareas.
  - **slice** `@WebMvcTest` del controller: 200 con el JSON de arriba y 404 con un proyecto inexistente.
- `mvn -q test` en verde al terminar, sin modificar tests existentes.

## Criterios de aceptación

- [ ] `GET /projects/2/summary` con el token de `ana` devuelve el JSON del ejemplo.
- [ ] `GET /projects/3/summary` devuelve ceros en los cinco números.
- [ ] `GET /projects/99/summary` devuelve 404.
- [ ] `mvn -q test` en verde: los tests de antes más los nuevos.


[cost: 1% used · $0.30 left]
````

</details>


---

<sub>5s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\evidencia\\dia4\\revision.md.**

`C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md`

```
File too large to read at once (41.4 KB). Consider using the rg tool to search within the file, or view with view_range to read specific sections.

[cost: 1% used · $0.30 left]
```


---

<sub>5s</sub>

### `rg`

**summary|Resumen|resumen**

`"summary|Resumen|resumen" in **/*.java (src\test\java)`

<details>
<summary>10 matches</summary>

```
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java:39:    void getResumen_proyectoExistente_devuelve200ConCadaCampo() throws Exception {
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java:42:        when(projectService.resumen(any(Project.class))).thenReturn(new ProjectSummaryResponse(2L, "App Móvil", 4,
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java:45:        mockMvc.perform(get("/projects/2/summary"))
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java:57:    void getResumen_proyectoInexistente_devuelve404() throws Exception {
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java:60:        mockMvc.perform(get("/projects/99/summary"))
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java:44:    void resumen_cuentaEstadosYTareasVencidas() throws TaskValidationException {
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java:52:                service.resumen(proyecto));
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java:56:    void resumen_proyectoSinTareas_devuelveTodosLosConteosEnCero() {
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java:61:                service.resumen(proyecto));

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>6s</sub>

### `glob`

**src/test/java/com/taskflow/\*\*/\*Project\*Test.java**

`"src/test/java/com/taskflow/**/*Project*Test.java"`

```
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\slice\ProjectControllerTest.java
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java

[cost: 1% used · $0.30 left]
```


---

<sub>7s</sub>

### `rg`

**Casos sin test**

`"Casos sin test" (evidencia\dia4\revision.md)`

<details>
<summary>13 matches</summary>

```
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md-1080-
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md-1081-| # | Gravedad | Archivo:línea | Punto de la checklist | Qué pasa | Qué harías |
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md-1082-|---|---|---|---|---|---|
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md-1083-| 1 | Sugerencia | `src/test/java/com/taskflow/slice/ProjectSummaryControllerTest.java:26` | Tests que prueban algo | `addFilters = false` desactiva los filtros de seguridad, así que los tests no verifican que la ruta dé 401 sin token, como pide la especificación. | Añadir una prueba de petición sin token con los filtros activos. |
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md-1084-
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md:1085:**Casos sin test:** petición sin token (401); acceso al resumen por cualquier usuario autenticado.
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md-1086-
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md-1087-Veredicto: APROBADO
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md-1088-
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md-1089----
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md-1090-
C:\Users\kirbi\taskflow-copilot-cameliak\evidencia\dia4\revision.md-1091-<sub>Generated by [GitHub Copilot CLI](https://github.com/features/copilot/cli)</sub>

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>7s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\src\\test\\java\\com\\taskflow\\unit\\ProjectSummaryServiceTest.java.**

`C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java`

<details>
<summary>54 lines</summary>

```
package com.taskflow.unit;

import com.taskflow.dto.ProjectSummaryResponse;
import com.taskflow.exception.TaskValidationException;
import com.taskflow.model.Priority;
import com.taskflow.model.Project;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.repository.ProjectRepository;
import com.taskflow.repository.TaskRepository;
import com.taskflow.repository.UserRepository;
import com.taskflow.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjectSummaryServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ProjectService service;

    private final Project proyecto = new Project(2L, "App Móvil", "Descripción", 1L, null);

    @Test
    void resumen_cuentaEstadosYTareasVencidas() throws TaskValidationException {
        when(taskRepository.findByProjectId(2L)).thenReturn(List.of(
                tarea(1L, TaskStatus.TODO, null),
                tarea(2L, TaskStatus.IN_PROGRESS, LocalDate.now().minusDays(1)),
                tarea(3L, TaskStatus.DONE, LocalDate.now().minusDays(1))));

        assertEquals(new ProjectSummaryResponse(2L, "App Móvil", 3,
                Map.of(TaskStatus.TODO, 1L, TaskStatus.IN_PROGRESS, 1L, TaskStatus.DONE, 1L), 1),
                service.resumen(proyecto));
    }

    @Test
    void resumen_proyectoSinTareas_devuelveTodosLosConteosEnCero() {
        when(taskRepository.findByProjectId(2L)).thenReturn(List.of());

        assertEquals(new ProjectSummaryResponse(2L, "App Móvil", 0,
                Map.of(TaskStatus.TODO, 0L, TaskStatus.IN_PROGRESS, 0L, TaskStatus.DONE, 0L), 0),
                service.resumen(proyecto));
    }

    private Task tarea(Long id, TaskStatus status, LocalDate dueDate) throws TaskValidationException {
        return new Task(id, "Tarea " + id, "Descripción", status, Priority.MED, 2L, 1L, dueDate);
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>7s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\src\\test\\java\\com\\taskflow\\slice\\ProjectSummaryControllerTest.java.**

`C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java`

<details>
<summary>54 lines</summary>

```
package com.taskflow.slice;

import com.taskflow.controller.ProjectController;
import com.taskflow.dto.ProjectSummaryResponse;
import com.taskflow.model.Project;
import com.taskflow.model.TaskStatus;
import com.taskflow.security.JwtAuthenticationFilter;
import com.taskflow.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProjectController.class)
@AutoConfigureMockMvc(addFilters = false)
class ProjectSummaryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProjectService projectService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Test
    void getResumen_proyectoExistente_devuelve200ConCadaCampo() throws Exception {
        when(projectService.buscarPorId(2L))
                .thenReturn(Optional.of(new Project(2L, "App Móvil", "Descripción", 1L, null)));
        when(projectService.resumen(any(Project.class))).thenReturn(new ProjectSummaryResponse(2L, "App Móvil", 4,
                Map.of(TaskStatus.TODO, 1L, TaskStatus.IN_PROGRESS, 2L, TaskStatus.DONE, 1L), 1));

        mockMvc.perform(get("/projects/2/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projectId").value(2))
                .andExpect(jsonPath("$.projectName").value("App Móvil"))
                .andExpect(jsonPath("$.totalTasks").value(4))
                .andExpect(jsonPath("$.byStatus.TODO").value(1))
                .andExpect(jsonPath("$.byStatus.IN_PROGRESS").value(2))
                .andExpect(jsonPath("$.byStatus.DONE").value(1))
                .andExpect(jsonPath("$.overdue").value(1));
    }

    @Test
    void getResumen_proyectoInexistente_devuelve404() throws Exception {
        when(projectService.buscarPorId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/projects/99/summary"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>7s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\.github\\skills\\crear-endpoint-taskflow\\plantillas.md.**

`C:\Users\kirbi\taskflow-copilot-cameliak\.github\skills\crear-endpoint-taskflow\plantillas.md`

<details>
<summary>168 lines</summary>

````
# Plantillas de la skill `crear-endpoint-taskflow`

> **Ejemplo, no el endpoint que te piden.** Todo este archivo implementa un endpoint inventado,
> `GET /projects/{id}/carga`, que cuenta cuántas tareas de un proyecto tienen responsable y cuántas
> no. Úsalo para copiar la **forma** (anotaciones, imports, nombres, estructura de los tests), no el
> contenido. El código de este archivo compila y sus tests pasan contra `taskflow-api` (verificado
> con Spring Boot 3.5.3).

Respuesta del ejemplo:

```json
{"projectId":1,"conResponsable":4,"sinResponsable":1}
```

## 1. DTO de salida — `src/main/java/com/taskflow/dto/CargaProyectoResponse.java`

```java
package com.taskflow.dto;

/**
 * CargaProyectoResponse — contrato de salida de GET /projects/{id}/carga.
 * Un record: Jackson lo serializa por sus componentes, en este orden.
 */
public record CargaProyectoResponse(
        Long projectId,
        long conResponsable,
        long sinResponsable
) {
}
```

## 2. Mapper — método nuevo en `src/main/java/com/taskflow/mapper/ProjectMapper.java`

```java
    /** Conteos ya calculados por el service -> DTO de salida de GET /projects/{id}/carga. */
    public static CargaProyectoResponse aCarga(Long projectId, long conResponsable, long sinResponsable) {
        return new CargaProyectoResponse(projectId, conResponsable, sinResponsable);
    }
```

(y el import `com.taskflow.dto.CargaProyectoResponse` arriba del archivo).

## 3. Service — método nuevo en `src/main/java/com/taskflow/service/ProjectService.java`

`ProjectService` ya tiene `taskRepository`: no hace falta inyectar nada nuevo. Recibe el proyecto ya
encontrado (el 404 lo resuelve el controller, como en `GET /projects/{id}/tasks`).

```java
    /**
     * Carga de un proyecto: cuántas de sus tareas tienen responsable y cuántas no.
     * Reutiliza ReportService.SIN_ASIGNAR (no reescribe la regla).
     */
    public CargaProyectoResponse carga(Project proyecto) {
        List<Task> tareas = taskRepository.findByProjectId(proyecto.getId());
        long sinResponsable = tareas.stream().filter(ReportService.SIN_ASIGNAR).count();
        return ProjectMapper.aCarga(proyecto.getId(), tareas.size() - sinResponsable, sinResponsable);
    }
```

(imports: `com.taskflow.dto.CargaProyectoResponse`, `com.taskflow.mapper.ProjectMapper`).

## 4. Controller — método nuevo en `src/main/java/com/taskflow/controller/ProjectController.java`

```java
    /** GET /projects/{id}/carga — 200 con los conteos; 404 uniforme si el proyecto no existe. */
    @Operation(summary = "Carga de un proyecto",
            description = "Cuántas tareas del proyecto tienen responsable y cuántas no. 404 si el proyecto no existe.")
    @GetMapping("/projects/{id}/carga")
    public CargaProyectoResponse getCarga(@PathVariable("id") Long id) {
        Project proyecto = projectService.buscarPorId(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        return projectService.carga(proyecto);
    }
```

(import: `com.taskflow.dto.CargaProyectoResponse`; `Project` y `ProjectNotFoundException` ya están importados).

## 5. Test unitario (clase nueva) — `src/test/java/com/taskflow/unit/CargaProyectoServiceTest.java`

```java
package com.taskflow.unit;

import com.taskflow.dto.CargaProyectoResponse;
import com.taskflow.exception.TaskValidationException;
import com.taskflow.model.Priority;
import com.taskflow.model.Project;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.repository.ProjectRepository;
import com.taskflow.repository.TaskRepository;
import com.taskflow.repository.UserRepository;
import com.taskflow.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

/** Unit de ProjectService.carga: sin Spring, repositorios mockeados, tareas reales. */
@ExtendWith(MockitoExtension.class)
class CargaProyectoServiceTest {

    // Un @Mock por CADA dependencia del constructor de ProjectService.
    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ProjectService service;

    private final Project proyecto = new Project(1L, "Plataforma", "d", 1L, null);

    @Test
    void carga_cuentaConYSinResponsable() throws TaskValidationException {
        when(taskRepository.findByProjectId(1L)).thenReturn(List.of(
                tarea(1L, 1L), tarea(2L, null), tarea(3L, 2L)));

        // 3 tareas y solo la 2 sin responsable -> 2 con, 1 sin (contado a mano, no copiado del código)
        assertEquals(new CargaProyectoResponse(1L, 2, 1), service.carga(proyecto));
    }

    @Test
    void carga_proyectoSinTareas_todoEnCero() {
        when(taskRepository.findByProjectId(1L)).thenReturn(List.of());

        assertEquals(new CargaProyectoResponse(1L, 0, 0), service.carga(proyecto));
    }

    private Task tarea(Long id, Long assigneeId) throws TaskValidationException {
        return new Task(id, "Tarea " + id, "d", TaskStatus.TODO, Priority.MED, 1L, assigneeId, null);
    }
}
```

## 6. Test slice (clase nueva) — `src/test/java/com/taskflow/slice/CargaProyectoControllerTest.java`

```java
package com.taskflow.slice;

import com.taskflow.controller.ProjectController;
import com.taskflow.dto.CargaProyectoResponse;
import com.taskflow.model.Project;
import com.taskflow.security.JwtAuthenticationFilter;
import com.taskflow.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Slice web de GET /projects/{id}/carga: solo la capa HTTP; la lógica se prueba en el unit. */
@WebMvcTest(ProjectController.class)
@AutoConfigureMockMvc(addFilters = false)   // la seguridad se prueba en integration/, no aquí
class CargaProyectoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProjectService projectService;

    // Sin este mock el slice intenta crear el filtro JWT real y falla por JwtService.
    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Test
    void getCarga_existente_devuelve200ConCadaCampo() throws Exception {
        when(projectService.buscarPorId(1L)).thenReturn(Optional.of(new Project(1L, "Plataforma", "d", 1L, null)));
        when(projectService.carga(any(Project.class))).thenReturn(new CargaProyectoResponse(1L, 4, 1));

        mockMvc.perform(get("/projects/1/carga"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projectId").value(1))
                .andExpect(jsonPath("$.conResponsable").value(4))
                .andExpect(jsonPath("$.sinResponsable").value(1));
    }

    @Test
    void getCarga_proyectoInexistente_devuelve404() throws Exception {
        when(projectService.buscarPorId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/projects/99/carga"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
```

## 7. Comprobar

```powershell
mvn -q test
```

Termina sin líneas `[ERROR]` y con código de salida 0. `git status --porcelain src/test` muestra solo
líneas que empiezan por `??` (archivos nuevos): ningún test existente cambió.


[cost: 1% used · $0.30 left]
````

</details>


---

<sub>10s</sub>

### `rg`

**JwtAuthenticationFilter|SecurityFilterChain|WithMockUser|Bearer |Authorization|unauthorized|401**

`"JwtAuthenticationFilter|SecurityFilterChain|WithMockUser|Bearer |Authorization|unauthorized|401" in **/*.java (src\test\java)`

<details>
<summary>43 matches</summary>

```
[grep content: 34 matches across 7 file(s) under C:/Users/kirbi/taskflow-copilot-cameliak/src/test/java/com/taskflow; delimited groups]

slice/ProjectSummaryControllerTest.java (2 match(es)):
  7: import com.taskflow.security.JwtAuthenticationFilter;
  36:     private JwtAuthenticationFilter jwtAuthenticationFilter;

slice/ProjectControllerTest.java (4 match(es)):
  9: import com.taskflow.security.JwtAuthenticationFilter;
  39:  * La seguridad (owner/ADMIN en el DELETE, 401/403) NO se prueba aquí: vive en integration/SecurityRulesTest
  44:  * así que aquí se inyecta el principal directo en el request con .principal(...). (@WithMockUser sería
  59:     private JwtAuthenticationFilter jwtAuthenticationFilter;

integration/AuthControllerTest.java (2 match(es)):
  91:     void login_passwordMalo_devuelve401() throws Exception {
  100:                 .andExpect(jsonPath("$.status").value(401));

integration/InfoControllerTest.java (2 match(es)):
  21:  * anyRequest().authenticated() y responde 401 -> el test ROJO obliga a añadir el permitAll (TDD
  36:         // SIN header Authorization: /info debe ser público (permitAll). Si falta la regla -> 401 y el test cae.

integration/FlujoCompletoE2ETest.java (6 match(es)):
  63:         String bearer = "Bearer " + token;
  67:                         .header("Authorization", bearer)
  87:                         .header("Authorization", bearer)
  97:                         .header("Authorization", bearer)
  104:         mockMvc.perform(get("/projects/" + proyectoId + "/tasks").header("Authorization", bearer))
  110:         mockMvc.perform(get("/tasks").header("Authorization", bearer))

slice/TaskControllerTest.java (5 match(es)):
  11: import com.taskflow.security.JwtAuthenticationFilter;
  51:  *      donde vive, en integration/. Sin esto, el slice aplica la seguridad default de Boot y TODO da 401.
  53:  * Tropiezo típico: el slice ESCANEA los Filter @Component, y JwtAuthenticationFilter arrastra
  55:  * @MockitoBean JwtAuthenticationFilter (se mockea el filtro para que el slice no cargue sus dependencias).
  77:     private JwtAuthenticationFilter jwtAuthenticationFilter;

integration/SecurityRulesTest.java (13 match(es)):
  24:  * @WithMockUser porque brincaría el filtro JWT, justo la pieza que se quiere probar.
  26:  * Cierra la tabla 401 vs 403 con evidencia (sin token 401; con token 200; luis no-owner 403; owner/admin
  52:      * Rutas protegidas SIN token -> 401, en un solo parametrizado. Cada ruta
  55:     @ParameterizedTest(name = "GET {0} sin token → 401")
  57:     void rutaProtegida_sinToken_devuelve401(String ruta) throws Exception {
  65:         mockMvc.perform(get("/projects").header("Authorization", "Bearer " + token))
  71:         // luis (USER) no es owner del proyecto 1 (es de ana) ni ADMIN -> 403 (NO 401: la API sabe quién es).
  73:         mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
  80:         mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
  87:         mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
  93:      * JWT; el try/catch del filtro responde 401 (no 500).
  96:     void getProjects_conTokenManipulado_devuelve401() throws Exception {
  102:         mockMvc.perform(get("/projects").header("Authorization", "Bearer " + manipulado))

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>10s</sub>

### `glob`

**src/test/java/com/taskflow/\*\*/\*{Security,Auth}\*Test.java**

`"src/test/java/com/taskflow/**/*{Security,Auth}*Test.java"`

```
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\SecurityRulesTest.java
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\AuthControllerTest.java

[cost: 1% used · $0.30 left]
```


---

<sub>10s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\src\\main\\java\\com\\taskflow\\config\\SecurityConfig.java.**

`C:\Users\kirbi\taskflow-copilot-cameliak\src\main\java\com\taskflow\config\SecurityConfig.java`

<details>
<summary>165 lines</summary>

```
package com.taskflow.config;

import com.taskflow.security.JwtAuthenticationFilter;
import jakarta.servlet.DispatcherType;
import java.util.List;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * SecurityConfig — la configuración de seguridad de la API. Reemplaza CADA default de
 * spring-boot-starter-security:
 *   - la SecurityFilterChain por defecto -> nuestra chain con lambda DSL (moderna: el
 *     WebSecurityConfigurerAdapter MURIÓ en Spring Security 6, los tutoriales viejos no compilan);
 *   - el usuario en memoria -> la tabla users (vía JpaUserDetailsService);
 *   - Basic Auth -> JWT stateless (nuestro JwtAuthenticationFilter).
 *
 * @EnableMethodSecurity habilita @PreAuthorize (la regla de owner en el DELETE de proyectos).
 * Decisión de diseño: reglas por URL para lo GRUESO (aquí) + UN @PreAuthorize para lo DATA-DRIVEN.
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    /**
     * La SecurityFilterChain. ORDEN de los matchers: de lo específico a lo general, y
     * anyRequest().authenticated() SIEMPRE al final (declararlo antes de un permitAll ->
     * IllegalStateException y la app NI ARRANCA).
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // CSRF deshabilitado: protege apps con SESIÓN/cookies (un atacante forja requests que
                // viajan con tu cookie). Con token en header no hay cookie que forjar. En una app
                // server-side con sesión NO se deshabilita.
                .csrf(csrf -> csrf.disable())
                // CORS ANTES que todo lo demas: sin esto, un frontend servido en otro origen
                // (localhost:5173, :3000, :4200...) ni siquiera llega. El navegador manda primero
                // un OPTIONS de preflight, ese OPTIONS no lleva token, cae en
                // anyRequest().authenticated() -> 401, y el navegador cancela la peticion real.
                // El sintoma que ve quien programa el front es un error de CORS que no menciona
                // autenticacion por ningun lado. Con .cors(), Spring Security atiende el preflight
                // ANTES de la cadena de autenticacion.
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .authorizeHttpRequests(auth -> auth
                        // ERROR primero, y no es un detalle: cuando Spring no encuentra un handler
                        // responde 404 y REENVIA a /error. Ese reenvio vuelve a pasar por esta cadena,
                        // /error no estaba permitido, y el resultado era un 401 "No autenticado" para
                        // CUALQUIER ruta mal escrita. Quien se equivocaba en una letra de la URL se
                        // ponia a arreglar su login, que no era el problema. Permitiendo el dispatch
                        // de ERROR, el codigo real (404) llega intacto al cliente.
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        // La UI estática (index.html, register.html,
                        // projects.html, project.html, help.html y sus css/js), que vive
                        // en src/main/resources/static/. Sin esta línea, anyRequest()
                        // .authenticated() devuelve 401 hasta para "/" y el navegador no
                        // llega ni a pintar el login: la UI no se puede servir desde aquí.
                        // Solo GET, y solo la raíz o rutas con extensión — el API no usa
                        // extensiones, así que no hay forma de que choquen.
                        .requestMatchers(HttpMethod.GET,
                                "/", "/*.html", "/css/**", "/js/**", "/favicon.ico").permitAll()
                        // Público: login/registro y las herramientas de doc/consola.
                        .requestMatchers("/auth/**").permitAll()
                        // /info: metadatos del servicio (nombre + versión) — PÚBLICO para el smoke
                        // test de un despliegue (curl http://<host>:8080/info). Sin esta línea
                        // heredaría anyRequest().authenticated() -> 401 sin token, y el smoke test
                        // no podría distinguir "no desplegado" de "desplegado y pidiendo login".
                        .requestMatchers("/info").permitAll()
                        .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
                        .requestMatchers("/h2-console/**").permitAll()
                        // Todo lo demás exige autenticación (sin token -> 401).
                        .anyRequest().authenticated())
                // Stateless: el servidor no guarda sesión; cada request se autoexplica con su token.
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Sin este entry point, el anónimo recibiría 403; lo forzamos a 401 JSON (la
                // distinción 401 vs 403 depende de esto).
                .exceptionHandling(eh -> eh
                        .authenticationEntryPoint(restAuthenticationEntryPoint())
                        .accessDeniedHandler(restAccessDeniedHandler()))
                // La consola H2 se pinta en un <frame>: permitir same-origin para que no salga en blanco.
                .headers(h -> h.frameOptions(f -> f.sameOrigin()))
                // Nuestro filtro JWT ANTES del de user/password: si hay Bearer válido, ya deja autenticado.
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    /**
     * CORS para frontends servidos en otro origen. Origen abierto A PROPOSITO: cada frontend corre en
     * su propio puerto (Vite 5173, CRA 3000, Angular 4200...) y mantener una lista de orígenes
     * sería pelearse con ella a cada cambio.
     *
     * allowCredentials queda en FALSE, y por eso "*" es admisible: el token viaja en la cabecera
     * Authorization, no en una cookie. Si algun dia se pasara a cookies, "*" dejaria de estar
     * permitido por la propia especificacion y habria que enumerar los origenes.
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration cfg = new CorsConfiguration();
        cfg.setAllowedOriginPatterns(List.of("*"));
        cfg.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        cfg.setAllowedHeaders(List.of("*"));
        cfg.setAllowCredentials(false);
        cfg.setMaxAge(3600L);   // el navegador cachea el preflight una hora
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", cfg);
        return source;
    }

    /** BCrypt: salt automático + factor de costo. El mismo password da hashes DISTINTOS -> matches(). */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * AuthenticationManager: Spring lo arma a partir de los
     * beans presentes (nuestro UserDetailsService + PasswordEncoder) en un DaoAuthenticationProvider.
     * Lo usa AuthService.login para verificar credenciales.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    /**
     * Entry point: responde 401 JSON cuando un request SIN autenticación toca un endpoint
     * protegido. "No sé quién eres" -> 401 (autenticación), distinto del 403 (autorización).
     */
    @Bean
    public AuthenticationEntryPoint restAuthenticationEntryPoint() {
        return (request, response, authException) -> {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.getWriter().write("{\"status\":401,\"message\":\"No autenticado: falta un token válido.\"}");
        };
    }

    /**
     * Access denied handler: 403 JSON cuando un usuario AUTENTICADO no tiene permiso
     * (la regla @PreAuthorize del owner al borrar un proyecto ajeno). Distinto del 401.
     */
    @Bean
    public AccessDeniedHandler restAccessDeniedHandler() {
        return (request, response, ex) -> {
            response.setStatus(HttpStatus.FORBIDDEN.value());
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.getWriter().write("{\"status\":403,\"message\":\"Sin permiso para esta operación.\"}");
        };
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>10s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\src\\main\\java\\com\\taskflow\\controller\\ProjectController.java.**

`C:\Users\kirbi\taskflow-copilot-cameliak\src\main\java\com\taskflow\controller\ProjectController.java`

<details>
<summary>134 lines</summary>

```
package com.taskflow.controller;

import com.taskflow.dto.ProjectRequest;
import com.taskflow.dto.ProjectResponse;
import com.taskflow.dto.ProjectSummaryResponse;
import com.taskflow.dto.TaskResponse;
import com.taskflow.exception.ProjectNotFoundException;
import com.taskflow.mapper.ProjectMapper;
import com.taskflow.mapper.TaskMapper;
import com.taskflow.model.Project;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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
 * ProjectController — la puerta HTTP de los proyectos: CRUD completo, en DTOs
 * (ProjectRequest / ProjectResponse); las tareas de un proyecto salen como TaskResponse.
 *
 * Repetición deliberada del patrón de TaskController: mismos gestos (201 + Location, @Valid, 404 vía
 * orElseThrow -> advice). Con el lado Project queda completa la tabla de endpoints de la API (menos /auth/*).
 */
@RestController
@Tag(name = "Projects", description = "CRUD de proyectos y sus tareas. Borrar un proyecto arrastra sus tareas (cascada).")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /** GET /projects — todos los proyectos como ProjectResponse. */
    @Operation(summary = "Lista todos los proyectos",
            description = "Devuelve todos los proyectos como ProjectResponse (lista vacía si no hay ninguno).")
    @GetMapping("/projects")
    public List<ProjectResponse> getProjects() {
        return projectService.listar().stream()
                .map(ProjectMapper::aResponse)
                .toList();
    }

    /** GET /projects/{id} — 200 con ProjectResponse; 404 uniforme si no existe. */
    @Operation(summary = "Obtiene un proyecto por id",
            description = "200 con el ProjectResponse; 404 uniforme si el id no existe.")
    @GetMapping("/projects/{id}")
    public ProjectResponse getProject(@PathVariable("id") Long id) {
        Project proyecto = projectService.buscarPorId(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        return ProjectMapper.aResponse(proyecto);
    }

    /** GET /projects/{id}/summary — resumen de tareas; 404 uniforme si no existe el proyecto. */
    @Operation(summary = "Resume las tareas de un proyecto",
            description = "Devuelve el total, el conteo por estado y las tareas vencidas; 404 si el proyecto no existe.")
    @GetMapping("/projects/{id}/summary")
    public ProjectSummaryResponse getResumen(@PathVariable("id") Long id) {
        Project proyecto = projectService.buscarPorId(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        return projectService.resumen(proyecto);
    }

    /**
     * GET /projects/{id}/tasks — las tareas de un proyecto como TaskResponse. Distinción clave:
     * proyecto inexistente -> 404 (orElseThrow); proyecto sin tareas -> 200 con []. El filtro
     * ?status= es opcional (mismo enum que /tasks). Delega en ProjectService.tareasDe.
     */
    @Operation(summary = "Lista las tareas de un proyecto",
            description = "Tareas del proyecto como TaskResponse; 404 si el proyecto no existe, 200 con [] si no tiene tareas. Filtro opcional ?status=.")
    @GetMapping("/projects/{id}/tasks")
    public List<TaskResponse> getTareasDeProyecto(
            @PathVariable("id") Long id,
            @RequestParam(name = "status", required = false) TaskStatus status) {   // status: opcional
        projectService.buscarPorId(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        List<Task> tareas = projectService.tareasDe(id);
        if (status != null) {                          // filtro opcional por estado
            tareas = tareas.stream().filter(t -> t.getStatus() == status).toList();
        }
        return tareas.stream().map(TaskMapper::aResponse).toList();
    }

    /**
     * POST /projects — 201 + Location a /projects/{id}. @Valid dispara Bean Validation (400 si falla).
     * El owner sale del JWT — el Authentication (inyectado por Spring Security) trae el username
     * del token; el service lo resuelve a ownerId. El dueño es QUIEN crea, no una constante.
     */
    @Operation(summary = "Crea un proyecto",
            description = "El owner se toma del usuario autenticado (el username del JWT).")
    @PostMapping("/projects")
    public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody ProjectRequest request,
                                                         Authentication authentication) {
        Project creado = projectService.crear(request, authentication.getName());
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/projects/{id}")
                .buildAndExpand(creado.getId())
                .toUri();
        return ResponseEntity.created(location).body(ProjectMapper.aResponse(creado));
    }

    /** PUT /projects/{id} — reemplazo COMPLETO. 200 con ProjectResponse; 404 si no existe. */
    @Operation(summary = "Reemplaza un proyecto",
            description = "Conserva id, owner y createdAt; name y description vienen del cuerpo.")
    @PutMapping("/projects/{id}")
    public ProjectResponse updateProject(@PathVariable("id") Long id,
                                         @Valid @RequestBody ProjectRequest request) {
        Project actualizado = projectService.reemplazar(id, request);
        return ProjectMapper.aResponse(actualizado);
    }

    /**
     * DELETE /projects/{id} — 204 No Content; 404 si no existe. Borra en cascada las tareas del
     * proyecto (regla "no Task sin Project").
     *
     * La regla de negocio, aplicada: @PreAuthorize se evalúa ANTES del método: pasa si el
     * usuario es ADMIN o es el owner del proyecto (bean @projectSecurity, data-driven). Un USER que no
     * es owner -> 403 (la API SÍ sabe quién es, por eso 403 y no 401). Proyecto inexistente ->
     * esOwner devuelve true a propósito para que hable el 404 del servicio.
     */
    @Operation(summary = "Borra un proyecto y sus tareas",
            description = "Solo ADMIN o el owner. Un USER no-owner recibe 403.")
    @PreAuthorize("hasRole('ADMIN') or @projectSecurity.esOwner(#id, authentication.name)")
    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable("id") Long id) {
        projectService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>13s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\src\\test\\java\\com\\taskflow\\integration\\SecurityRulesTest.java.**

`C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\SecurityRulesTest.java`

<details>
<summary>95 lines</summary>

```
package com.taskflow.integration;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * SecurityRulesTest — INTEGRACIÓN: la seguridad se prueba DONDE VIVE (decisión de diseño: el
 * slice NO prueba seguridad — la prueba el contexto completo con token real). Patrón: TOKEN
 * REAL en el setup (login vía MockMvc contra los usuarios semilla) con el helper tokenDe. NO se usa
 * @WithMockUser porque brincaría el filtro JWT, justo la pieza que se quiere probar.
 *
 * Cierra la tabla 401 vs 403 con evidencia (sin token 401; con token 200; luis no-owner 403; owner/admin
 * 204), más un parametrizado de rutas protegidas sin token.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class SecurityRulesTest {

    @Autowired
    private MockMvc mockMvc;

    /** Helper: login real contra un usuario semilla; devuelve su JWT. */
    private String tokenDe(String username, String password) throws Exception {
        String body = """
                { "username": "%s", "password": "%s" }
                """.formatted(username, password);
        String json = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(json, "$.token");
    }

    /**
     * Rutas protegidas SIN token -> 401, en un solo parametrizado. Cada ruta
     * es un test independiente en el reporte; añadir una ruta protegida = añadir un string, no un método.
     */
    @ParameterizedTest(name = "GET {0} sin token → 401")
    @ValueSource(strings = {"/projects", "/tasks", "/projects/1/tasks"})
    void rutaProtegida_sinToken_devuelve401(String ruta) throws Exception {
        mockMvc.perform(get(ruta))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void getProjects_conTokenDeAna_devuelve200() throws Exception {
        String token = tokenDe("ana", "ana123");
        mockMvc.perform(get("/projects").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void deleteProject_comoLuisNoOwner_devuelve403() throws Exception {
        // luis (USER) no es owner del proyecto 1 (es de ana) ni ADMIN -> 403 (NO 401: la API sabe quién es).
        String token = tokenDe("luis", "luis123");
        mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    @Test
    void deleteProject_comoAnaOwner_devuelve204() throws Exception {
        String token = tokenDe("ana", "ana123");
        mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteProject_comoAdmin_devuelve204() throws Exception {
        String token = tokenDe("admin", "admin123");
        mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }

    /**
     * Token MANIPULADO: se altera un carácter de la firma. El parser lanza DENTRO del filtro
     * JWT; el try/catch del filtro responde 401 (no 500).
     */
    @Test
    void getProjects_conTokenManipulado_devuelve401() throws Exception {
        String token = tokenDe("ana", "ana123");
        String[] parts = token.split("\\.");
        char[] firma = parts[2].toCharArray();
        firma[0] = (firma[0] == 'A') ? 'B' : 'A';
        String manipulado = parts[0] + "." + parts[1] + "." + new String(firma);
        mockMvc.perform(get("/projects").header("Authorization", "Bearer " + manipulado))
                .andExpect(status().isUnauthorized());
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>13s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\src\\test\\java\\com\\taskflow\\integration\\FlujoCompletoE2ETest.java.**

`C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\FlujoCompletoE2ETest.java`

<details>
<summary>103 lines</summary>

```
package com.taskflow.integration;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * FlujoCompletoE2ETest — el test de INTEGRACIÓN de verdad. @SpringBootTest levanta TODO el contexto
 * (JPA, seguridad, seeder, advice) y automatiza PARA SIEMPRE el recorrido completo de un usuario:
 * un solo test-viaje que prueba seguridad + advice + JPA + dominio JUNTOS, UNA vez. Esto es lo que el
 * slice ya NO necesita repetir (cada capa se prueba donde es barata; el flujo entero, una vez).
 *
 * Disciplina que en CI es ley: el test CREA SUS PROPIOS DATOS (register de un usuario nuevo)
 * — no depende de la semilla. Corre sobre H2 en memoria (perfil test); @Transactional -> rollback.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class FlujoCompletoE2ETest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void viajeCompleto_registerLoginCrearCompletarYVerificar() throws Exception {
        // 1) REGISTER — usuario propio nuevo (nada de semilla). La respuesta trae su id -> será el assignee.
        String registerBody = """
                {
                  "username": "e2e_maria",
                  "email": "e2e_maria@taskflow.dev",
                  "password": "maria123"
                }
                """;
        String registerJson = mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerBody))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        int usuarioId = JsonPath.read(registerJson, "$.id");

        // 2) LOGIN — extraer el token del JSON.
        String loginJson = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "username": "e2e_maria", "password": "maria123" }
                                """))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        String token = JsonPath.read(loginJson, "$.token");
        String bearer = "Bearer " + token;

        // 3) CREAR PROYECTO (con Bearer) -> extraer su id.
        String proyectoJson = mockMvc.perform(post("/projects")
                        .header("Authorization", bearer)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "name": "Proyecto E2E", "description": "Viaje completo" }
                                """))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        int proyectoId = JsonPath.read(proyectoJson, "$.id");

        // 4) CREAR TAREA bajo el proyecto, asignada al usuario que devolvió register -> extraer su id.
        String tareaBody = """
                {
                  "title": "Preparar el release",
                  "description": "El primero end-to-end",
                  "priority": "HIGH",
                  "assigneeId": %d,
                  "dueDate": "2099-12-31"
                }
                """.formatted(usuarioId);
        String tareaJson = mockMvc.perform(post("/projects/" + proyectoId + "/tasks")
                        .header("Authorization", bearer)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(tareaBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("TODO"))
                .andReturn().getResponse().getContentAsString();
        int tareaId = JsonPath.read(tareaJson, "$.id");

        // 5) PATCH a DONE (con assignee presente, la regla lo permite).
        mockMvc.perform(patch("/tasks/" + tareaId + "/status")
                        .header("Authorization", bearer)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"status\": \"DONE\" }"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DONE"));

        // 6) VERIFICAR: las tareas del proyecto muestran la tarea en DONE.
        mockMvc.perform(get("/projects/" + proyectoId + "/tasks").header("Authorization", bearer))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].status").value("DONE"));

        // 7) Bonus barato: GET /tasks (ejercita listar() -> POR_URGENCIA) responde 200 con el token.
        mockMvc.perform(get("/tasks").header("Authorization", bearer))
                .andExpect(status().isOk());
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>13s</sub>

### `rg`

**@ActiveProfiles|@SpringBootTest|spring.profiles.active|perfil test|JwtService**

`"@ActiveProfiles|@SpringBootTest|spring.profiles.active|perfil test|JwtService" in **/*.java (src\test\java\com\taskflow\integration)`

<details>
<summary>16 matches</summary>

```
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\SecurityRulesTest.java:29:@SpringBootTest
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\SecurityRulesTest.java:31:@ActiveProfiles("test")
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\FlujoCompletoE2ETest.java:20: * FlujoCompletoE2ETest — el test de INTEGRACIÓN de verdad. @SpringBootTest levanta TODO el contexto
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\FlujoCompletoE2ETest.java:26: * — no depende de la semilla. Corre sobre H2 en memoria (perfil test); @Transactional -> rollback.
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\FlujoCompletoE2ETest.java:28:@SpringBootTest
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\FlujoCompletoE2ETest.java:30:@ActiveProfiles("test")
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\AuthControllerTest.java:22: * seguridad + JPA + advice reales; por eso VIVEN en integration/. @SpringBootTest + MockMvc, perfil
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\AuthControllerTest.java:25:@SpringBootTest
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\AuthControllerTest.java:27:@ActiveProfiles("test")
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\TaskflowApiApplicationTests.java:11: * @ActiveProfiles("test"): H2 EN MEMORIA del perfil test — NO escribe en data/taskflow.mv.db.
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\TaskflowApiApplicationTests.java:13:@SpringBootTest
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\TaskflowApiApplicationTests.java:14:@ActiveProfiles("test")
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\InfoControllerTest.java:19: * @SpringBootTest + MockMvc, perfil test (H2 en memoria). Se escribe PRIMERO, con la expectativa
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\InfoControllerTest.java:26:@SpringBootTest
C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\InfoControllerTest.java:28:@ActiveProfiles("test")

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>13s</sub>

### `view`

**view the file at C:\\Users\\kirbi\\taskflow-copilot-cameliak\\src\\test\\java\\com\\taskflow\\integration\\AuthControllerTest.java.**

`C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\AuthControllerTest.java`

<details>
<summary>89 lines</summary>

```
package com.taskflow.integration;

import com.taskflow.model.User;
import com.taskflow.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * AuthControllerTest — INTEGRACIÓN (register/login sobre el contexto completo). SON integración: tocan
 * seguridad + JPA + advice reales; por eso VIVEN en integration/. @SpringBootTest + MockMvc, perfil
 * test (H2 en memoria), @Transactional.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Test
    void register_usuarioNuevo_devuelve201HasheaYNoDevuelvePassword() throws Exception {
        String body = """
                {
                  "username": "carla",
                  "email": "carla@taskflow.dev",
                  "password": "carla123"
                }
                """;

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("carla"))
                .andExpect(jsonPath("$.role").value("USER"))
                .andExpect(jsonPath("$.passwordHash").doesNotExist());

        User guardado = userRepository.findByUsername("carla").orElseThrow();
        assertThat(guardado.getPasswordHash()).startsWith("$2");
        assertThat(guardado.getPasswordHash()).isNotEqualTo("carla123");
    }

    @Test
    void register_usernameDuplicado_devuelve409() throws Exception {
        String body = """
                {
                  "username": "ana",
                  "email": "otra-ana@taskflow.dev",
                  "password": "otro-pass"
                }
                """;

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));
    }

    @Test
    void login_credencialesValidas_devuelve200ConToken() throws Exception {
        String body = """
                { "username": "ana", "password": "ana123" }
                """;

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value(matchesPattern("[^.]+\\.[^.]+\\.[^.]+")));
    }

    @Test
    void login_passwordMalo_devuelve401() throws Exception {
        String body = """
                { "username": "ana", "password": "password-incorrecto" }
                """;

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401));
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>19s</sub>

### Copilot

Los tests actuales ya cubren conteos, proyecto vacío, JSON y 404; faltan los dos casos de seguridad señalados. Los agregaré como integración con filtros JWT reales, sin modificar pruebas existentes.

---

<sub>19s</sub>

### `apply_patch`

<details>
<summary>Arguments</summary>

```json
"*** Begin Patch\n*** Add File: src/test/java/com/taskflow/integration/ProjectSummarySecurityTest.java\n+package com.taskflow.integration;\n+\n+import com.jayway.jsonpath.JsonPath;\n+import org.junit.jupiter.api.Test;\n+import org.springframework.beans.factory.annotation.Autowired;\n+import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;\n+import org.springframework.boot.test.context.SpringBootTest;\n+import org.springframework.http.MediaType;\n+import org.springframework.test.context.ActiveProfiles;\n+import org.springframework.test.web.servlet.MockMvc;\n+import org.springframework.transaction.annotation.Transactional;\n+\n+import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;\n+import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;\n+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;\n+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;\n+\n+@SpringBootTest\n+@AutoConfigureMockMvc\n+@ActiveProfiles(\"test\")\n+@Transactional\n+class ProjectSummarySecurityTest {\n+\n+    @Autowired\n+    private MockMvc mockMvc;\n+\n+    @Test\n+    void getResumen_sinToken_devuelve401() throws Exception {\n+        mockMvc.perform(get(\"/projects/1/summary\"))\n+                .andExpect(status().isUnauthorized())\n+                .andExpect(jsonPath(\"$.status\").value(401));\n+    }\n+\n+    @Test\n+    void getResumen_comoUsuarioAutenticadoNoOwner_devuelve200() throws Exception {\n+        String login = \"\"\"\n+                { \"username\": \"luis\", \"password\": \"luis123\" }\n+                \"\"\";\n+        String respuestaLogin = mockMvc.perform(post(\"/auth/login\")\n+                        .contentType(MediaType.APPLICATION_JSON)\n+                        .content(login))\n+                .andExpect(status().isOk())\n+                .andReturn().getResponse().getContentAsString();\n+        String token = JsonPath.read(respuestaLogin, \"$.token\");\n+\n+        mockMvc.perform(get(\"/projects/1/summary\")\n+                        .header(\"Authorization\", \"Bearer \" + token))\n+                .andExpect(status().isOk())\n+                .andExpect(jsonPath(\"$.projectId\").value(1))\n+                .andExpect(jsonPath(\"$.projectName\").exists());\n+    }\n+}\n*** End Patch\n"
```

</details>

```
Added 1 file(s): C:\Users\kirbi\taskflow-copilot-cameliak\src\test\java\com\taskflow\integration\ProjectSummarySecurityTest.java

[cost: 2% used · $0.29 left]
```


---

<sub>42s</sub>

### `powershell`

**Ejecuta la suite de pruebas Maven**

<details>
<summary>Arguments</summary>

```json
{
  "command": "mvn -q test",
  "description": "Ejecuta la suite de pruebas Maven",
  "initial_wait": 180,
  "mode": "sync"
}
```

</details>

<details>
<summary>7 lines</summary>

```
Output too large to read at once (29.8 KB). Saved to: C:\Users\kirbi\AppData\Local\Temp\1796675443862-copilot-tool-output-2336-dd337901-2927-411f-96f1-86a51e9a5f35.txt
Consider using tools like rg (for searching), head/tail (for viewing start/end), view with view_range (for specific sections), or jq (for JSON) to examine portions of the output.

Preview (first 500 chars):
14:30:31.083 [main] INFO org.springframework.test.context.support.AnnotationConfigContextLoaderUtils -- Could not detect default configuration classes for test class [com.taskflow.integration.AuthControllerTest]: AuthControllerTest does not declare any static, non-private, non-final, nested classes annotated with @Configuration.
14:30:31.375 [main] INFO org.springframework.boot.test.context.SpringBootTestContextBootstrapper -- Found @SpringBootConfiguration com.taskflow.TaskflowApiApplication fo
<shellId: 0 completed with exit code 0>

[cost: 2% used · $0.29 left]
```

</details>


---

<sub>44s</sub>

### Copilot

Añadí `ProjectSummarySecurityTest` con los casos que faltaban: `getResumen_sinToken_devuelve401` y `getResumen_comoUsuarioAutenticadoNoOwner_devuelve200` (Luis accede al resumen del proyecto de Ana). `mvn -q test` pasó.

---

<sub>Generated by [GitHub Copilot CLI](https://github.com/features/copilot/cli)</sub>
