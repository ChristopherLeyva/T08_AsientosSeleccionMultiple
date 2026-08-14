# Automatización de pruebas (QA AUTOMATION)

**Rol responsable:** 🤖 QA AUTOMATION — Genesis Rodríguez.
**Sistema:** EventPass (página local `web/index.html`).
**Funcionalidad:** Selección múltiple de asientos.

## Punto de partida

La parte de **QA TESTER (pruebas manuales)** ya está desarrollada:

- Matriz de casos de prueba: `../CasosDePrueba/MatrizCasosPrueba.md` (CP-01 a CP-04).
- Evidencias de ejecución: `../CasosDePrueba/Evidencias/`.
- Reporte de defectos: `../ReporteDeDefectos/ReporteDefectos.md`.
- La funcionalidad a probar es la página `../web/index.html`.

La base automatizada ya está en `../src/` (proyecto Maven con JUnit 5) con los 4
casos como pruebas, pero la lógica (`../src/main/java/com/christopher/testing/service/SeleccionDeAsientos.java`)
**contiene 3 fallas intencionales** marcadas como `FALLA n` que hacen fallar 3 pruebas.

## Fallas intencionales detectadas por las pruebas

Ejecutar y verificar:

```bash
mvn test
```

Resultado actual: **5 pruebas, 3 fallan** (CP-02, CP-03 y CP-04) y 1 pasa (CP-01).
Las fallas en la lógica son:

- `FALLA 1` — `seleccionar()` permite seleccionar un asiento **ocupado** (CP-03 falla).
- `FALLA 2` — `deseleccionar()` no deselecciona realmente el asiento (CP-02 falla).
- `FALLA 3` — `confirmarReserva()` confirma la reserva **aunque no haya asientos** (CP-04 falla).

El objetivo de la QA Automation es **corregir cada `FALLA n`** en
`SeleccionDeAsientos.java` hasta que las 5 pruebas pasen, y registrar el defecto
correspondiente en `../ReporteDeDefectos/ReporteDefectos.md` (explicando qué se
encontró y cómo se corrigió).

## Pasos que debe seguir la QA Automation

1. Revisar la matriz de casos y los resultados de la ejecución manual.
2. Corregir las `FALLA n` de la lógica para que `mvn test` pase (5/5).
3. Seleccionar **2 casos** de los 4 para automatizar y **justificar la selección**
   (frecuencia, repetitividad, tiempo manual, estabilidad, facilidad de validación,
   costo de mantenimiento). Sugerencia: `CP-01` y `CP-04` son repetitivos y fáciles
   de validar; `CP-03` depende de asientos ocupados predefinidos.
4. Implementar/completar las 2 pruebas automatizadas con la herramienta indicada.
   Requisitos del reto:
   - Nombres descriptivos.
   - Ejecutar las acciones necesarias.
   - Validaciones mediante **assertions**.
   - Mostrar claramente si la prueba pasó o falló.
   - Estructura organizada.
   - Reejecutables sin modificar el código de prueba.
5. Documentar en este `README.md`: herramienta utilizada, casos automatizados e
   **instrucciones para ejecutar las pruebas**.
6. Actualizar el `README.md` raíz con el estado final (casos automatizados y
   comparación manual vs. automatizada).

## Requisitos del reto para esta carpeta (entregable 3 y 4)

- Repositorio de GitHub con las 2 pruebas automatizadas y archivos necesarios.
- README con: integrantes y roles, funcionalidad asignada, casos de prueba realizados,
  casos automatizados, herramienta utilizada e instrucciones de ejecución.