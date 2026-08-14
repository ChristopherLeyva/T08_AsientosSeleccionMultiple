# Matriz de casos de prueba — Selección múltiple de asientos

**Rol responsable:** 🔎 QA TESTER — Lucas Leyva (apoyo: María Ávila).
**🤖 QA Automation:** Génesis Rodriguez.
**Sistema:** EventPass (página local `web/index.html`).
**Funcionalidad:** Selección múltiple de asientos.
**Fecha de ejecución automatizada:** 2026-08-14.

> **Cómo ejecutar:** abrir `web/index.html` en el navegador, seguir los pasos de cada
> caso, anotar el resultado obtenido y el estado (PASS/FAIL), y guardar una captura
> en `Evidencias/` con el prefijo del caso (ej. `CP-01_...png`).
>
> **Ejecución automatizada:** `mvn test` desde la raíz del proyecto.

---

## CP-01 – Selección de múltiples asientos disponibles

| Campo | Detalle |
|---|---|
| **ID** | CP-01 |
| **Nombre** | Selección de múltiples asientos disponibles |
| **Precondiciones** | La página de selección de asientos está abierta; los asientos F5-A1, F5-A2 y F5-A3 están disponibles (verdes). |
| **Datos de entrada** | Asientos F5-A1, F5-A2, F5-A3. |
| **Pasos** | 1. Hacer clic en el asiento F5-A1. 2. Hacer clic en el asiento F5-A2. 3. Hacer clic en el asiento F5-A3. 4. Verificar el resumen. |
| **Resultado esperado** | Los 3 asientos quedan seleccionados (azules); el resumen muestra 3 asientos y total S/ 150.00. |
| **Resultado obtenido** | Los 3 asientos quedaron seleccionados correctamente; `cantidadSeleccionada()` = 3, `totalSeleccion()` = 150.0. |
| **Estado** | ✅ PASS |
| **Test automatizado** | `CP01SeleccionMultipleAsientosTest.seleccionarVariosAsientosDisponibles` |

---

## CP-02 – Deseleccionar un asiento y recalcular resumen

| Campo | Detalle |
|---|---|
| **ID** | CP-02 |
| **Nombre** | Deseleccionar un asiento previamente elegido |
| **Precondiciones** | La página está abierta con los asientos F5-A1 y F5-A2 seleccionados. |
| **Datos de entrada** | Asiento F5-A1 (ya seleccionado). |
| **Pasos** | 1. Hacer clic nuevamente en el asiento F5-A1. 2. Verificar el resumen. |
| **Resultado esperado** | F5-A1 deja de estar seleccionado (vuelve a verde); el resumen muestra 1 asiento y total S/ 50.00. |
| **Resultado obtenido** | F5-A1 fue deseleccionado correctamente; `cantidadSeleccionada()` = 1, `totalSeleccion()` = 50.0. |
| **Estado** | ✅ PASS |
| **Test automatizado** | `CP02DeseleccionarAsientoTest.deseleccionarUnAsientoRecalculaResumen` |

---

## CP-03 – Intentar seleccionar un asiento ocupado

| Campo | Detalle |
|---|---|
| **ID** | CP-03 |
| **Nombre** | Intentar seleccionar un asiento ocupado o no disponible |
| **Precondiciones** | La página está abierta; el asiento F5-A4 está ocupado (rojo). |
| **Datos de entrada** | Asiento F5-A4 (ocupado). |
| **Pasos** | 1. Hacer clic en el asiento F5-A4. 2. Verificar si el asiento cambia de estado o si el resumen lo incluye. |
| **Resultado esperado** | El sistema no permite seleccionar F5-A4: permanece en rojo, no se marca como seleccionado y no se suma al resumen. |
| **Resultado obtenido** | `seleccionar("F5-A4")` retornó `false`; el asiento no fue marcado como seleccionado; `cantidadSeleccionada()` = 0. |
| **Estado** | ✅ PASS |
| **Test automatizado** | `CP03AsientoOcupadoNoSeleccionableTest.asientoOcupadoNoSePuedeSeleccionar` |

---

## CP-04 – Confirmar reserva sin asientos seleccionados

| Campo | Detalle |
|---|---|
| **ID** | CP-04 |
| **Nombre** | Confirmar reserva sin haber seleccionado asientos |
| **Precondiciones** | La página está abierta sin ningún asiento seleccionado. |
| **Datos de entrada** | Ningún asiento seleccionado. |
| **Pasos** | 1. Hacer clic en "Confirmar reserva". 2. Verificar la respuesta del sistema. |
| **Resultado esperado** | El sistema bloquea la reserva y muestra el mensaje "Debe seleccionar al menos un asiento". |
| **Resultado obtenido** | `confirmarReserva()` retornó mensaje con "al menos un asiento"; la reserva fue bloqueada correctamente. |
| **Estado** | ✅ PASS |
| **Test automatizado** | `CP04ConfirmarSinAsientosTest.confirmarSinAsientosMuestraMensajeDeValidacion` |

---

## CP-04b – Confirmar reserva con asientos seleccionados

| Campo | Detalle |
|---|---|
| **ID** | CP-04b |
| **Nombre** | Confirmar reserva con asientos previamente seleccionados |
| **Precondiciones** | La página está abierta con los asientos F1-A1 y F1-A2 seleccionados. |
| **Datos de entrada** | Asientos F1-A1, F1-A2. |
| **Pasos** | 1. Seleccionar F1-A1 y F1-A2. 2. Hacer clic en "Confirmar reserva". 3. Verificar la respuesta del sistema. |
| **Resultado esperado** | El sistema confirma la reserva con mensaje que incluye "Reserva confirmada" y la cantidad de asientos. |
| **Resultado obtenido** | `confirmarReserva()` retornó mensaje con "Reserva confirmada" y "2 asiento". |
| **Estado** | ✅ PASS |
| **Test automatizado** | `CP04ConfirmarSinAsientosTest.confirmarConAsientosConfirmaReserva` |

---

## Resumen de ejecución automatizada

| ID | Resultado esperado | Resultado obtenido | Estado |
|---|---|---|---|
| CP-01 | 3 asientos seleccionados, total S/ 150.00 | 3 asientos, total 150.0 ✓ | ✅ PASS |
| CP-02 | Deselección correcta, 1 asiento, total S/ 50.00 | 1 asiento, total 50.0 ✓ | ✅ PASS |
| CP-03 | Asiento ocupado no seleccionable | `seleccionar()` retorna `false`, sin cambio de estado ✓ | ✅ PASS |
| CP-04 | Reserva bloqueada con mensaje de validación | Mensaje contiene "al menos un asiento" ✓ | ✅ PASS |
| CP-04b | Reserva confirmada con mensaje de éxito | Mensaje contiene "Reserva confirmada" ✓ | ✅ PASS |

**Tests ejecutados:** 5 | **PASS:** 5 | **FAIL:** 0

> Resultado `mvn test`: **BUILD SUCCESS** — 2026-08-14

## Evidencias

Guardar en `Evidencias/` con los nombres: `CP-01_seleccion.png`, `CP-02_deseleccion.png`,
`CP-03_asiento_ocupado.png`, `CP-04_reserva_bloqueada.png`.
