# AGENTS.md

## Estructura

- `models`: entidades JPA (`Alumno`, `Nota`).
- `SessionFactoryProvider`: Singleton que crea la `SessionFactory` a partir de `hibernate.cfg.xml`.
- `repositories`: interfaz `Repository` y `AlumnoRepository` con solo los métodos necesarios.
- `services`: lógica de la aplicación (`AlumnoService`).
- `Main`: programa de prueba.

## Normas

- Java 21, Maven, Hibernate 6 y MySQL 8.
- No añadir métodos al repositorio que no se usen.
- Los datos de prueba no se deben duplicar.
