package com.christopher.testing;

import com.christopher.testing.service.SeleccionDeAsientos;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * CP-02 – Deseleccionar un asiento previamente elegido.
 * Resultado esperado: el asiento deja de estar seleccionado y el resumen se recalcula.
 */
class CP02DeseleccionarAsientoTest {

    @Test
    void deseleccionarUnAsientoRecalculaResumen() {
        SeleccionDeAsientos sistema = new SeleccionDeAsientos();
        sistema.seleccionar("F5-A1");
        sistema.seleccionar("F5-A2");

        sistema.deseleccionar("F5-A1");

        assertFalse(sistema.asientoSeleccionado("F5-A1"));
        assertTrue(sistema.asientoSeleccionado("F5-A2"));
        assertEquals(1, sistema.cantidadSeleccionada());
        assertEquals(50.0, sistema.totalSeleccion());
    }
}