package com.christopher.testing;

import com.christopher.testing.service.SeleccionDeAsientos;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * CP-01 – Selección de múltiples asientos disponibles.
 * Resultado esperado: los asientos quedan seleccionados y el resumen se actualiza.
 */
class CP01SeleccionMultipleAsientosTest {

    @Test
    void seleccionarVariosAsientosDisponibles() {
        SeleccionDeAsientos sistema = new SeleccionDeAsientos();

        boolean ok1 = sistema.seleccionar("F5-A1");
        boolean ok2 = sistema.seleccionar("F5-A2");
        boolean ok3 = sistema.seleccionar("F5-A3");

        // Verificar que la selección fue aceptada
        assertTrue(ok1, "F5-A1 debería poder seleccionarse");
        assertTrue(ok2, "F5-A2 debería poder seleccionarse");
        assertTrue(ok3, "F5-A3 debería poder seleccionarse");

        // Verificar que cada asiento quedó marcado
        assertTrue(sistema.asientoSeleccionado("F5-A1"), "F5-A1 debe estar seleccionado");
        assertTrue(sistema.asientoSeleccionado("F5-A2"), "F5-A2 debe estar seleccionado");
        assertTrue(sistema.asientoSeleccionado("F5-A3"), "F5-A3 debe estar seleccionado");

        // Verificar el resumen
        assertEquals(3, sistema.cantidadSeleccionada(), "Deben haber 3 asientos seleccionados");

        // FIX: usar delta en comparación de double para evitar errores de punto flotante
        assertEquals(150.0, sistema.totalSeleccion(), 0.001, "El total debe ser S/ 150.00");
    }

    @Test
    void seleccionarMismoAsientoDosVecesLoDeselecciona() {
        SeleccionDeAsientos sistema = new SeleccionDeAsientos();

        // Primera selección: asiento queda seleccionado
        sistema.seleccionar("F5-A1");
        assertTrue(sistema.asientoSeleccionado("F5-A1"), "Tras la primera selección debe quedar marcado");

        // Segunda selección: toggle — debe quedar deseleccionado
        sistema.seleccionar("F5-A1");
        assertFalse(sistema.asientoSeleccionado("F5-A1"), "Tras la segunda selección debe quedar desmarcado (toggle)");
        assertEquals(0, sistema.cantidadSeleccionada(), "El resumen debe volver a 0");
    }
}
