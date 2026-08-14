package com.christopher.testing;

import com.christopher.testing.service.SeleccionDeAsientos;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

        assertTrue(ok1);
        assertTrue(ok2);
        assertTrue(ok3);
        assertTrue(sistema.asientoSeleccionado("F5-A1"));
        assertTrue(sistema.asientoSeleccionado("F5-A2"));
        assertTrue(sistema.asientoSeleccionado("F5-A3"));
        assertEquals(3, sistema.cantidadSeleccionada());
        assertEquals(150.0, sistema.totalSeleccion());
    }
}