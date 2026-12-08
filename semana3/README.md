# Proyecto final · Semana 3 · GitHub Copilot

**Alumno:** `Kirbith Alberto Cubillas Hernández` · **Usuario de GitHub:** `CameliaK`

## 1. Qué construí

| | Feature | Especificación |
|---|---|---|
| [x] | `GET /tasks/search?q=` — buscar tareas por título | [`specs/search.md`](../specs/search.md) |

## 2. El pull request

- **URL del PR (mergeado):** `https://github.com/CameliaK/taskflow-copilot-cameliak/pull/5`
- **Commit del merge en `main`:** `83fef14 Merge pull request #5 from CameliaK/feature/search`
- **Comentarios de Copilot code review:** `1`

## 3. Cómo lo hice

| Paso | Qué hice | Evidencia |
|---|---|---|
| Rama y spec | `git switch -c feature/search` y copié la spec a `specs/` | `git log --oneline main..feature/search` (antes del merge) |
| Implementación | `copilot -p` con skill `crear-endpoint-taskflow` y `gpt-6-luna` | `semana3/sesion-implementacion.md` (tiene la línea `Skill "crear-endpoint-taskflow" loaded successfully`) |
| Revisión | agente `revisor` sobre `semana3/proyecto-final.diff` | `semana3/revision.md` (termina con `Veredicto:`) |
| Tests | `mvn test` en verde | `Tests run: 84, Failures: 0, Errors: 0, Skipped: 0` |
| Comprobación REST | `verificar.ps1` con `casos-search.ps1` | sección 5 de este documento |
| Code review | Copilot en el PR, 1 comentario cierto aplicado | la pestaña *Files changed* del PR |

## 4. Qué hizo el agente y qué corregí yo

| # | Qué hizo mal el agente (archivo) | Quién lo detectó | Cómo quedó corregido |
|---|---|---|---|
| 1 | Revisor Sugerencia #1: `BusquedaTareasControllerTest.java` le faltan tests para `q=API`, `q=zzz`, `q` solo espacios y petición sin token (401) | agente `revisor` | No aplicado: la spec exige exactamente 2 tests en el controlador (`q=api → 200` y sin `q → 400`); los otros casos ya los cubre `casos-search.ps1` en `verificar.ps1`. Veredicto del revisor: CAMBIOS PEDIDOS (hallazgo solo Sugerencia, sin Bloquea ni Corregir). |
| 2 | Smoke test de `q=zzz` en `casos-search.ps1` (líneas 37-38): aceptaba `[{}]`, `{}` o `null` como lista vacía válida porque `IdsDe` filtra con `Where-Object { $_ }` produciendo `ids=` vacío en todos esos casos | Copilot code review (PR #5) | Aplicado con `copilot -p "Lee semana3/code-review.md …"` (gpt-6-luna, 0.51 AI Credits); la comprobación ahora usa `$r.Cuerpo -is [array] -and $r.Cuerpo.Count -eq 0`. `verificar.ps1` → RESULTADO: 14/14 OK. |

**Lo que el agente hizo bien a la primera**: implementó `TaskService.buscarPorTitulo` y `TaskController.searchTasks` correctamente (repositorio existente, strip, sort, 400 con mensaje uniforme); escribió `BusquedaTareasServiceTest` y `BusquedaTareasControllerTest` con todos los casos que exige la spec; `mvn test` pasó a la primera sin ningún follow-up.

## 5. Comprobaciones REST

```text
Repositorio: C:\Users\kirbi\taskflow-copilot-cameliak
URL de la app: http://127.0.0.1:8080
Empaquetando con Maven (mvn -q package -DskipTests), tarda unos segundos...
App arrancando (PID 23808). Esperando a que /info responda...
App lista en 6 s.
[OK]    GET /tasks/overdue devuelve solo la tarea 7
[OK]    GET /tasks/unassigned devuelve las tareas 4 y 6
[OK]    GET /projects/1/summary
[OK]    GET /projects/2/summary
[OK]    GET /projects/3/summary
[OK]    GET /projects/99/summary responde 404
[OK]    GET /projects/1/summary sin token responde 401
[OK]    GET /tasks/search?q=api devuelve 9 y 5, en ese orden
[OK]    GET /tasks/search?q=API devuelve lo mismo (no distingue mayúsculas)
[OK]    GET /tasks/search?q=zzz devuelve 200 con []
[OK]    GET /tasks/search?q=(espacios) responde 400 con el mensaje de la spec
[OK]    GET /tasks/search sin q responde 400 con el mensaje de la spec
[OK]    GET /tasks/search sin token responde 401
App detenida (PID 23808).
[OK]    App apagada: el puerto 8080 ya no responde
RESULTADO: 14/14 OK
```

## 6. Créditos de la semana

| Qué | AI credits |
|---|---|
| Usados en diciembre según github.com (incluye semanas anteriores si usaste Copilot antes) | `957` |
| Implementación con la skill (`AI Credits` del PF-2) | `0.96` |
| Revisión del `revisor` (`AI Credits` del PF-3) | `0.27` |
| Correcciones del PF-4 y del PF-6, si hubo (`AI Credits`) | `0.51` (PF-4: 0 no ejecutado · PF-6: 0.51 · fuente: --usage-output-file) |
