# Automatización de pruebas (QA AUTOMATION)

**Rol responsable:** 🤖 QA AUTOMATION — Génesis Rodriguez.
**Sistema:** EventPass (página local `web/index.html`).
**Funcionalidad:** Selección múltiple de asientos.
**Fecha de ejecución:** 2026-08-14.

---

## Integrantes y roles

| Rol | Nombre |
|---|---|
| 👤 QA Lead | Carlos Guerrero |
| 🔎 QA Tester | Lucas Leyva |
| 🤖 QA Automation | Génesis Rodriguez |
| 🔎 QA Tester | María Avila |

---

## Funcionalidad asignada

Selección múltiple de asientos en la plataforma **EventPass** (`web/index.html`).

El sistema debe permitir:
- Seleccionar varios asientos disponibles simultáneamente.
- Deseleccionar asientos previamente elegidos.
- Impedir la selección de asientos ocupados o reservados.
- Bloquear la confirmación de reserva cuando no hay asientos seleccionados.

---

## Herramienta utilizada

**JUnit 5 (Jupiter)** sobre un proyecto **Maven** con Java 17.

| Herramienta | Versión |
|---|---|
| JUnit Jupiter | 5.12.2 |
| Maven Surefire Plugin | 3.5.2 |
| Java | 17 |

La lógica de negocio está desacoplada de la UI (`web/index.html`), lo que permite
probarla directamente sin necesidad de un navegador.

---

## Casos de prueba automatizados

Se automatizaron los **5 casos** contemplados en la matriz, cubriendo los 4 IDs
de la suite (CP-01 a CP-04, con CP-04 particionado en dos escenarios):

| Test class | ID | Escenario |
|---|---|---|
| `CP01SeleccionMultipleAsientosTest` | CP-01 | Selección de múltiples asientos disponibles |
| `CP02DeseleccionarAsientoTest` | CP-02 | Deseleccionar un asiento y recalcular resumen |
| `CP03AsientoOcupadoNoSeleccionableTest` | CP-03 | Asiento ocupado no seleccionable |
| `CP04ConfirmarSinAsientosTest` | CP-04 | Confirmar reserva sin asientos — muestra mensaje de validación |
| `CP04ConfirmarSinAsientosTest` | CP-04b | Confirmar reserva con asientos — confirma correctamente |

### Justificación de la selección

Se priorizaron estos casos por:

- **Alta repetitividad** — flujos de selección y confirmación se ejecutan en cada ciclo de regresión.
- **Validación objetiva** — las aserciones verifican valores concretos (cantidad, total, mensajes de texto).
- **Independencia de UI** — la capa de servicio es estable y no requiere driver de navegador.
- **Cobertura de caminos críticos** — CP-03 y CP-04 cubren las dos reglas de negocio más importantes (asientos ocupados y reserva vacía).

---

## Fallas detectadas y corregidas

Antes de las correcciones, `mvn test` arrojaba **3 fallos** sobre 5 pruebas:

| Defecto | Método afectado | Test que lo detectó | Estado |
|---|---|---|---|
| DF-01: Asiento ocupado podía ser seleccionado | `seleccionar()` | CP-03 | ✅ Corregido |
| DF-02: `deseleccionar()` no actualizaba el estado | `deseleccionar()` | CP-02 | ✅ Corregido |
| DF-03: `confirmarReserva()` no validaba selección vacía | `confirmarReserva()` | CP-04 | ✅ Corregido |

Detalle completo en [`../ReporteDeDefectos/ReporteDefectos.md`](../ReporteDeDefectos/ReporteDefectos.md).

---

## Instrucciones para ejecutar las pruebas

### Requisitos previos

- Java 17 o superior instalado y en el `PATH`.
- Apache Maven instalado y en el `PATH`.

### Ejecución completa

Desde la raíz del proyecto (`T08_AsientosSeleccionMultiple/`):

```bash
mvn test
```

### Resultado esperado

```
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

### Ejecución de un test individual

```bash
mvn test -Dtest=CP01SeleccionMultipleAsientosTest
mvn test -Dtest=CP02DeseleccionarAsientoTest
mvn test -Dtest=CP03AsientoOcupadoNoSeleccionableTest
mvn test -Dtest=CP04ConfirmarSinAsientosTest
```

### Ubicación de reportes

Los reportes generados por Surefire quedan en:

```
target/surefire-reports/
```

---

## Comparativa manual vs. automatizada

| Criterio | Prueba manual | Prueba automatizada |
|---|---|---|
| Tiempo de ejecución | ~15 min (4 casos) | ~7 seg (5 casos) |
| Repetibilidad | Depende del tester | 100% reproducible |
| Detección de regresiones | Solo en ciclos planificados | En cada `mvn test` |
| Cobertura de UI | Total (navegador real) | No (solo lógica de negocio) |
| Configuración inicial | Ninguna | Java + Maven |

---

## Estructura del proyecto

```
T08_AsientosSeleccionMultiple/
├── pom.xml
├── web/
│   └── index.html                          # UI en el navegador
├── src/
│   ├── main/java/com/christopher/testing/
│   │   ├── model/
│   │   │   ├── Asiento.java
│   │   │   └── EstadoAsiento.java
│   │   └── service/
│   │       └── SeleccionDeAsientos.java    # Lógica (bugs corregidos)
│   └── test/java/com/christopher/testing/
│       ├── CP01SeleccionMultipleAsientosTest.java
│       ├── CP02DeseleccionarAsientoTest.java
│       ├── CP03AsientoOcupadoNoSeleccionableTest.java
│       └── CP04ConfirmarSinAsientosTest.java
├── CasosDePrueba/
│   └── MatrizCasosPrueba.md
├── ReporteDeDefectos/
│   └── ReporteDefectos.md
└── Automatizacion/
    └── README.md                           # Este archivo
```
