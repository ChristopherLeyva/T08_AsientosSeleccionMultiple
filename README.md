# T08_AsientosSeleccionMultiple

Repositorio del reto **Quality Quest | Desafío Código de Calidad** — Sistema **EventPass**, Equipo 08.

> "La calidad no se supone: se prueba, se verifica y se demuestra."

## De qué trata

EventPass es una plataforma web para la gestión y reserva de entradas de eventos.
Para este reto no se desarrolla el sistema completo: se evalúa una funcionalidad
proporcionada mediante pruebas **manuales** y **automatizadas**.

**Funcionalidad asignada al equipo 08:** *Selección múltiple de asientos*.
El usuario elige varios asientos en el mapa de asientos de un evento, ve el resumen
de su selección y confirma la reserva. El sistema debe impedir seleccionar asientos
ocupados y bloquear la reserva sin asientos.

## Integrantes y roles

| Rol | Integrante |
|---|---|
| 👤 QA LEAD | Carlos Guerrero |
| 🔎 QA TESTER | Christopher Leyva |
| 🤖 QA AUTOMATION | Genesis Rodríguez |
| 🔎 QA TESTER | María Ávila |

## Contenido (parte de QA TESTER — pruebas manuales)

Autor: **Christopher Leyva**.

- `web/index.html` — la funcionalidad a probar (página web de selección de asientos).
- `CasosDePrueba/MatrizCasosPrueba.md` — los 4 casos de prueba (CP-01 a CP-04) con
  precondiciones, datos, pasos, resultado esperado/obtenido y estado PASS/FAIL.
- `CasosDePrueba/Evidencias/` — capturas de pantalla de la ejecución.
- `ReporteDeDefectos/ReporteDefectos.md` — plantilla y registro de defectos (si hay FAIL).

## Contenido (base para QA AUTOMATION — Genesis Rodríguez)

Autor: **Genesis Rodríguez** (completa desde acá).

- `pom.xml` — proyecto Maven con JUnit 5 (herramienta de automatización).
- `src/main/java/com/christopher/testing/` — modelo (`Asiento`, `EstadoAsiento`) y la
  lógica de la funcionalidad (`service/SeleccionDeAsientos.java`), con el mismo
  comportamiento que `web/index.html`.
- `src/test/java/com/christopher/testing/` — casos CP-01 a CP-04 como pruebas
  automatizadas (JUnit). Ejecutar con `mvn test`.

## Cómo ejecutar las pruebas manuales

1. Abrir `web/index.html` en el navegador.
2. Seguir los pasos de cada caso de la matriz (`CasosDePrueba/MatrizCasosPrueba.md`).
3. Anotar el **resultado obtenido** y el **estado (PASS/FAIL)** en la matriz.
4. Guardar una captura por caso en `CasosDePrueba/Evidencias/`.
5. Si un caso falla, registrar el defecto en `ReporteDeDefectos/ReporteDefectos.md`.

## Casos de prueba

| ID | Nombre |
|---|---|
| CP-01 | Selección de múltiples asientos disponibles |
| CP-02 | Deseleccionar un asiento y recalcular resumen |
| CP-03 | Intentar seleccionar un asiento ocupado |
| CP-04 | Confirmar reserva sin asientos seleccionados |

## Estado

- [x] Página web de la funcionalidad (`web/index.html`).
- [x] 4 casos de prueba diseñados (CP-01 a CP-04).
- [ ] Ejecución manual con resultados y evidencias (QA TESTER).
- [ ] Registro de defectos (si corresponde).
- [ ] Selección de 2 casos para automatizar (QA AUTOMATION).
- [ ] Implementación de pruebas automatizadas (QA AUTOMATION).
- [ ] Comparación manual vs. automatizada.
- [ ] Video de demostración.

## Nota para la compañera (QA AUTOMATION)

Trabajar en la carpeta `Automatizacion/` siguiendo su `README.md`. La página a
automatizar es `web/index.html` y los casos a considerar son los de la matriz.