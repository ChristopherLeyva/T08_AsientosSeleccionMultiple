# Matriz de casos de prueba — Selección múltiple de asientos

**Rol responsable:** 🔎 QA TESTER — Christopher Leyva (apoyo: María Ávila).
**Sistema:** EventPass (página local `web/index.html`).
**Funcionalidad:** Selección múltiple de asientos.

> **Cómo ejecutar:** abrir `web/index.html` en el navegador, seguir los pasos de cada
> caso, anotar el resultado obtenido y el estado (PASS/FAIL), y guardar una captura
> en `Evidencias/` con el prefijo del caso (ej. `CP-01_...png`).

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
| **Resultado obtenido** | *(Pendiente de ejecución)* |
| **Estado** | *(Pendiente)* |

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
| **Resultado obtenido** | *(Pendiente de ejecución)* |
| **Estado** | *(Pendiente)* |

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
| **Resultado obtenido** | *(Pendiente de ejecución)* |
| **Estado** | *(Pendiente)* |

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
| **Resultado obtenido** | *(Pendiente de ejecución)* |
| **Estado** | *(Pendiente)* |

---

## Resumen de ejecución

| ID | Resultado esperado | Resultado obtenido | Estado |
|---|---|---|---|
| CP-01 | 3 asientos seleccionados, total S/ 150.00 | *(Pendiente)* | *(Pendiente)* |
| CP-02 | Deselección correcta, 1 asiento, total S/ 50.00 | *(Pendiente)* | *(Pendiente)* |
| CP-03 | Asiento ocupado no seleccionable | *(Pendiente)* | *(Pendiente)* |
| CP-04 | Reserva bloqueada con mensaje de validación | *(Pendiente)* | *(Pendiente)* |

## Evidencias

Guardar en `Evidencias/` con los nombres: `CP-01_seleccion.png`, `CP-02_deseleccion.png`,
`CP-03_asiento_ocupado.png`, `CP-04_reserva_bloqueada.png`.