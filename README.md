# Alumnos IA

Proyecto de 2º DAM: capa de datos con Hibernate y chat con LangChain4j.

## Ejercicio 1: capa de datos con Hibernate

- Modelo: `Alumno` 1 ─── N `Nota`.
- `AlumnoRepository`: `guardar`, `listarTodos` y `buscarPorNombre`.
- `AlumnoService`: usa el repositorio y carga 4 alumnos de prueba solo si la tabla está vacía, así que no se duplican aunque se ejecute varias veces.

### Cómo ejecutarlo

1. Arranca MySQL (usuario `root`, contraseña `root`):
   ```bash
   docker compose up -d
   ```
   Si usas un MySQL local con otra contraseña, cámbiala en `src/main/resources/hibernate.cfg.xml`.
2. Ejecuta la clase `org.example.Main`.

Salida: todos los alumnos con sus notas y media, y después la búsqueda de "Ana".

## Etiquetas

| Etiqueta | Contenido |
|---|---|
| `ejercicio-1` | Capa de datos con Hibernate |
