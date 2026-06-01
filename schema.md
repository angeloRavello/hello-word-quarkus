# Esquema de Historial de Proyecto

Estructura de archivos `.md` para documentar el historial y evolución de un proyecto.

---

## Estructura de Directorios

```
project/
├── schema.md                    # Este archivo — mapa general de la estructura
├── README.md                    # Descripción general del proyecto
│
├── historial/
│   ├── index.md                 # Índice cronológico de todos los registros
│   ├── YYYY-MM-DD_titulo.md     # Entrada de historial por fecha
│   └── ...
│
├── decisiones/
│   ├── index.md                 # Índice de decisiones de arquitectura/diseño
│   ├── ADR-001_titulo.md        # Architecture Decision Record (ADR)
│   ├── ADR-002_titulo.md
│   └── ...
│
├── versiones/
│   ├── index.md                 # Índice de versiones lanzadas
│   ├── v0.1.0.md                # Notas de versión
│   ├── v1.0.0.md
│   └── ...
│
├── tareas/
│   ├── backlog.md               # Tareas pendientes
│   ├── en-progreso.md           # Tareas activas
│   └── completadas.md           # Tareas terminadas
│
└── contexto/
    ├── objetivo.md              # Propósito y alcance del proyecto
    ├── stakeholders.md          # Partes involucradas
    └── glosario.md              # Términos y definiciones
```

---

## Plantillas

### `historial/YYYY-MM-DD_titulo.md`

```markdown
# YYYY-MM-DD — Título del Registro

**Autor:** nombre
**Tipo:** [feature | fix | refactor | diseño | reunión | otro]

## Resumen
Descripción breve de qué ocurrió o qué se decidió.

## Detalle
Explicación extendida, contexto, razonamiento.

## Impacto
Qué cambió como resultado de esto.

## Referencias
- [Enlace o archivo relacionado]
```

---

### `decisiones/ADR-NNN_titulo.md`

```markdown
# ADR-NNN — Título de la Decisión

**Estado:** [propuesta | aceptada | deprecada | reemplazada por ADR-XXX]
**Fecha:** YYYY-MM-DD

## Contexto
Por qué fue necesario tomar esta decisión.

## Opciones consideradas
1. Opción A — pros/contras
2. Opción B — pros/contras

## Decisión
Qué se eligió y por qué.

## Consecuencias
Efectos positivos y negativos esperados.
```

---

### `versiones/vX.Y.Z.md`

```markdown
# vX.Y.Z — YYYY-MM-DD

## Novedades
- Descripción de nuevas funcionalidades.

## Cambios
- Modificaciones a funcionalidades existentes.

## Correcciones
- Bugs resueltos.

## Breaking Changes
- Cambios incompatibles con versiones anteriores (si aplica).
```

---

## Convenciones

| Elemento          | Convención                                      |
|-------------------|-------------------------------------------------|
| Nombres de archivo| `kebab-case` o `YYYY-MM-DD_prefijo-titulo.md`   |
| Fechas            | ISO 8601: `YYYY-MM-DD`                          |
| Versiones         | Semantic Versioning: `vMAJOR.MINOR.PATCH`       |
| ADR numbering     | Tres dígitos con ceros: `ADR-001`, `ADR-012`    |
| Encabezados       | Un solo `#` por archivo (nivel H1 único)        |
| Estado de tareas  | `[ ]` pendiente · `[x]` completada              |
