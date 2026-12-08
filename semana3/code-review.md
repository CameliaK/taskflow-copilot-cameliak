# Comentarios de Copilot code review — PR #5 feature/search

## Comentario cierto

**Archivo:** `.github/skills/verificar-taskflow/casos-search.ps1`, líneas 37–38

**Texto del comentario:**
El smoke test acepta respuestas no vacías como válidas: el caso q=zzz acepta [{}], {} o null en lugar de exigir un arreglo JSON vacío.

**Líneas afectadas:**
```powershell
$r = Pedir '/tasks/search?q=zzz' $auth
Informar 'GET /tasks/search?q=zzz devuelve 200 con []' "HTTP $($r.Codigo) ids=$(IdsDe $r.Cuerpo)" 'HTTP 200 ids='
```

**Por qué es cierto:**
La función `IdsDe` filtra elementos falsy con `Where-Object { $_ }` y extrae `.id`. Con `[{}]`, `{}` o `null`
todos producen `ids=` (cadena vacía), igual que una lista vacía real `[]`. El test pasa aunque la app
devuelva datos incorrectos. La comprobación correcta es verificar que el cuerpo sea un arreglo vacío,
no confiar en que `ids=` sea vacío.
