# Grootology-Autenticacion

> Breve descripción de una línea sobre qué hace el sistema y qué problema resuelve.

---

# Tabla de Contenido

- Equipo
- Requerimientos
- Arquitectura
- Stack Tecnológico
- Diagramas
- Gestión del Proyecto
- Pruebas y Calidad
- Demo
- Referencias

---

# Equipo

**Nombre del equipo**

| Integrante     | 
|----------------|
| Sheldon Cooper | 
| Walter White   |
| Tony Stark     | 
| Jesse Pinkman  | 
| R2-D2          | 

---

# Requerimientos por módulo

---

## Requerimientos Funcionales

| ID | Requerimiento | Módulo |
|----|---------------|--------|
| RF-01 | Login de usuarios | Seguridad |
| RF-02 | Gestión de datos | Core |

---

## Requerimientos No Funcionales

| ID | Requerimiento | Métrica |
|----|----------------|---------|
| RNF-01 | Disponibilidad | 99.9% |
| RNF-02 | Tiempo respuesta | < 2s |
| RNF-03 | Seguridad | JWT / OAuth |

---

# Arquitectura

## Arquitectura General

Descripción de arquitectura usada:

- Monolítica / Microservicios
- Patrón MVC
- Clean Architecture
- Hexagonal (si aplica)

---

# Stack Tecnológico

| Área | Tecnologías |
|------|-------------|
| Backend | Java 21, Spring Boot |
| Frontend | React / Angular |
| API | REST, OpenAPI |
| Seguridad | Spring Security, JWT |
| SQL | PostgreSQL |
| NoSQL | MongoDB |
| Testing | JUnit, Mockito |
| DevOps | Docker, GitHub Actions |
| Calidad | SonarCloud, JaCoCo |

---

# Diagramas

## Contexto
- [Diagrama de contexto](docs/diagramas/contexto.png)

## Casos de Uso
- [Casos de uso](docs/diagramas/casos-uso.png)

## Diagrama de Clases
- [Diagrama de clases](docs/diagramas/clases.png)

## Componentes
- [Diagrama de componentes](docs/diagramas/componentes.png)

## Entidad Relación
- [ER Diagram](docs/diagramas/er.png)

## Secuencia

- [01 Registro usuario](docs/secuencia/registro.md)
- [02 Login](docs/secuencia/login.md)
- [03 Gestión principal](docs/secuencia/modulo.md)

---

# Gestión del Proyecto

## Metodología

- Scrum

## Sprints

| Sprint | Objetivo | Estado |
|-------|----------|--------|
| Sprint 1 | Setup proyecto | ✅ |
| Sprint 2 | Core features | 🚧 |

---

# Pruebas

## Estrategia

- Unitarias
- Integración
- End to End
- Carga

## Reporte

[Ver reporte pruebas](docs/testing/pruebas.md)

---

# Cobertura

Reporte generado con **JaCoCo** y analizado con **SonarCloud**

| Métrica | Cubierto | Total | Cobertura |
|---|---|---|---|
| Líneas | 1964 | 2188 | 90% |
| Ramas | 509 | 745 | 68% |
| Métodos | 744 | 794 | 94% |

## Calidad

- Bugs: 0 críticos
- Code Smells: X
- Deuda técnica: Baja
- Quality Gate: ✅ Passed

---

# Demo por módulo

## Video Demo
- [Demo módulo](link-demo)

## Capturas 

- Agregar screenshots aquí.

---

# Referencias

- Documentación oficial Spring
- PostgreSQL docs
- OpenAPI
- Papers / fuentes usadas

---
