# AGENTS.md

## Estructura

- `models`: entidades JPA (`Alumno`, `Nota`).
- `SessionFactoryProvider`: Singleton que crea la `SessionFactory` a partir de `hibernate.cfg.xml`.
- `repositories`: interfaz `Repository` y `AlumnoRepository` con solo los métodos necesarios.
- `services`: lógica de la aplicación (`AlumnoService`).
- `ia`: `ChatModelProvider` (elige Ollama o Groq) y `ChatConsola` (chat por consola sin base de datos).
- `Main`: programa de prueba.

## Normas

- Java 21, Maven, Hibernate 6, MySQL 8 y LangChain4j.
- La API key de Groq se lee de la variable de entorno `GROQ_API_KEY`; nunca se escribe en el código.
- No añadir métodos al repositorio que no se usen.
- Los datos de prueba no se deben duplicar.
