# Agente orquestador

Proyecto de 2º DAM: capa de datos con Hibernate y chat con LangChain4j.

## Ejercicio 1: capa de datos con Hibernate

- Modelo: `Alumno` 1 ─── N `Nota`.
- `AlumnoRepository`: `guardar`, `listarTodos` y `buscarPorNombre`.
- `AlumnoService`: usa el repositorio y carga 4 alumnos de prueba solo si la tabla está vacía, así que no se duplican aunque se ejecute varias veces.

### Cómo ejecutarlo

1. Arranca MySQL (usuario `alumnos`, contraseña `alumnos`):
   ```bash
   docker compose up -d
   ```
   Si usas un MySQL local con otra contraseña, cámbiala en `src/main/resources/hibernate.cfg.xml`.
2. Ejecuta la clase `org.example.Main`.

Salida: todos los alumnos con sus notas y media, y después la búsqueda de "Ana".

## Ejercicio 2: chat con LangChain4j

- `ia/ChatModelProvider`: devuelve el `ChatModel` que se va a usar (Ollama o Groq).
- `ia/ChatConsola`: bucle por consola que envía cada mensaje al modelo y muestra la respuesta. Termina al escribir `salir`. No usa la base de datos.

### Cambiar de Ollama a Groq

En `ChatModelProvider.getChatModel()` se cambia una sola línea:

```java
return crearOllama();   // Ollama en local
return crearGroq();     // Groq
```

- **Ollama**: tener Ollama arrancado y el modelo descargado: `ollama pull llama3.2`.
- **Groq**: crear una API key en https://console.groq.com y guardarla en la variable de entorno `GROQ_API_KEY` (en IntelliJ: *Run > Edit Configurations > Environment variables*). Se usa el modelo `openai/gpt-oss-20b` (Groq retiró `llama-3.3-70b-versatile` en agosto de 2026).

Ejecuta la clase `org.example.ia.ChatConsola`.

## Etiquetas

| Etiqueta | Contenido |
|---|---|
| `ejercicio-1` | Capa de datos con Hibernate |
| `ejercicio-2` | Chat con LangChain4j |
