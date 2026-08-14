# Reporte de defectos — Selección múltiple de asientos

**Rol responsable:** 🔎 QA TESTER — Lucas Leyva (apoyo: María Ávila).
**🤖 QA Automation:** Génesis Rodriguez.
**Sistema:** EventPass (página local `web/index.html`).
**Funcionalidad:** Selección múltiple de asientos.

> Los defectos fueron identificados mediante ejecución automatizada (`mvn test`).
> Luego de corregidos, todos los tests pasan en el segundo ciclo de ejecución.

---

## Estado del reporte

| Campo | Detalle |
|---|---|
| Defectos registrados | 3 |
| Defectos corregidos | 3 |
| Pruebas ejecutadas (1er ciclo) | 5 |
| Fallos detectados (1er ciclo) | 3 |
| Pruebas ejecutadas (2do ciclo) | 5 |
| Fallos detectados (2do ciclo) | 0 |
| Última actualización | 2026-08-14 |

---

## Defectos encontrados

---

### DF-01 — Asiento ocupado puede ser seleccionado

| Campo | Descripción |
|---|---|
| **ID del defecto** | DF-01 |
| **Título** | El sistema permite seleccionar asientos ocupados |
| **Descripción** | El método `seleccionar()` en `SeleccionDeAsientos.java` no validaba el estado del asiento antes de marcarlo. Un asiento con estado `OCUPADO` o `RESERVADO` podía ser seleccionado como si estuviera disponible. |
| **Pasos para reproducir** | 1. Crear instancia de `SeleccionDeAsientos`. 2. Llamar `seleccionar("F5-A4")` (asiento ocupado). 3. El método retornaba `true` y el asiento quedaba marcado como seleccionado. |
| **Resultado esperado** | `seleccionar("F5-A4")` debe retornar `false`; el asiento no debe cambiar de estado. |
| **Resultado obtenido** | `seleccionar("F5-A4")` retornaba `true`; el asiento quedaba marcado como seleccionado. |
| **Clase afectada** | `com.christopher.testing.service.SeleccionDeAsientos` — método `seleccionar()` |
| **Test que lo detectó** | `CP03AsientoOcupadoNoSeleccionableTest.asientoOcupadoNoSePuedeSeleccionar` |
| **Severidad** | 🔴 Alta — permite reservar asientos no disponibles |
| **Estado** | ✅ Corregido |
| **Corrección aplicada** | Se añadió la validación `!asiento.estaDisponible()` como condición de guarda al inicio del método. Si el asiento no está disponible, retorna `false` sin modificar el estado. |

---

### DF-02 — El método `deseleccionar()` no deselecciona el asiento

| Campo | Descripción |
|---|---|
| **ID del defecto** | DF-02 |
| **Título** | `deseleccionar()` retorna `true` sin cambiar el estado del asiento |
| **Descripción** | El método `deseleccionar()` en `SeleccionDeAsientos.java` no llamaba a `asiento.setSeleccionado(false)`. Retornaba `true` indicando éxito, pero el asiento permanecía seleccionado. Esto provocaba que el resumen no se recalculara correctamente. |
| **Pasos para reproducir** | 1. Crear instancia de `SeleccionDeAsientos`. 2. Seleccionar F5-A1 y F5-A2. 3. Llamar `deseleccionar("F5-A1")`. 4. Verificar `asientoSeleccionado("F5-A1")` — seguía en `true`. |
| **Resultado esperado** | `asientoSeleccionado("F5-A1")` debe retornar `false` después de deseleccionar; `cantidadSeleccionada()` debe ser 1. |
| **Resultado obtenido** | `asientoSeleccionado("F5-A1")` continuaba en `true`; `cantidadSeleccionada()` seguía en 2. |
| **Clase afectada** | `com.christopher.testing.service.SeleccionDeAsientos` — método `deseleccionar()` |
| **Test que lo detectó** | `CP02DeseleccionarAsientoTest.deseleccionarUnAsientoRecalculaResumen` |
| **Severidad** | 🔴 Alta — el usuario no puede quitar asientos de su selección |
| **Estado** | ✅ Corregido |
| **Corrección aplicada** | Se añadió `asiento.setSeleccionado(false)` antes del `return true` en el método `deseleccionar()`. |

---

### DF-03 — Se confirma la reserva aunque no haya asientos seleccionados

| Campo | Descripción |
|---|---|
| **ID del defecto** | DF-03 |
| **Título** | `confirmarReserva()` no valida si hay asientos seleccionados |
| **Descripción** | El método `confirmarReserva()` retornaba siempre un mensaje de éxito sin verificar si `cantidadSeleccionada() > 0`. Esto permitía confirmar una reserva vacía, lo que es inválido desde el punto de vista del negocio. |
| **Pasos para reproducir** | 1. Crear instancia de `SeleccionDeAsientos`. 2. Sin seleccionar ningún asiento, llamar `confirmarReserva()`. 3. El método retornaba "Reserva confirmada para 0 asiento(s)...". |
| **Resultado esperado** | Cuando no hay asientos seleccionados, `confirmarReserva()` debe retornar el mensaje "Debe seleccionar al menos un asiento." |
| **Resultado obtenido** | `confirmarReserva()` retornaba "Reserva confirmada para 0 asiento(s). Total: S/ 0.0". |
| **Clase afectada** | `com.christopher.testing.service.SeleccionDeAsientos` — método `confirmarReserva()` |
| **Test que lo detectó** | `CP04ConfirmarSinAsientosTest.confirmarSinAsientosMuestraMensajeDeValidacion` |
| **Severidad** | 🟠 Media — genera reservas inválidas con 0 asientos |
| **Estado** | ✅ Corregido |
| **Corrección aplicada** | Se añadió una guarda al inicio del método: si `cantidadSeleccionada() == 0`, retorna `MENSAJE_SIN_ASIENTOS` ("Debe seleccionar al menos un asiento."). Solo en caso contrario procede con el mensaje de confirmación. |

---

## Resumen de defectos

| ID | Título | Severidad | Test asociado | Estado |
|---|---|---|---|---|
| DF-01 | Asiento ocupado puede ser seleccionado | 🔴 Alta | CP-03 | ✅ Corregido |
| DF-02 | `deseleccionar()` no cambia el estado del asiento | 🔴 Alta | CP-02 | ✅ Corregido |
| DF-03 | `confirmarReserva()` no valida selección vacía | 🟠 Media | CP-04 | ✅ Corregido |

---

## Resultado final tras correcciones

```
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Todos los casos de prueba pasan después de aplicar las correcciones indicadas en este reporte.
