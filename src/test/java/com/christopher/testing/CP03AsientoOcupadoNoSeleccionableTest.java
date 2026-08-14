package com.christopher.testing;

import com.christopher.testing.service.SeleccionDeAsientos;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * CP-03 – Intentar seleccionar un asiento ocupado o no disponible.
 * Resultado esperado: el sistema no permite seleccionarlo.
 */
class CP03AsientoOcupadoNoSeleccionableTest {

    @Test
    void asientoOcupadoNoSePuedeSeleccionar() {
        SeleccionDeAsientos sistema = new SeleccionDeAsientos();

        assertTrue(sistema.asientoOcupado("F5-A4"));

        boolean aceptado = sistema.seleccionar("F5-A4");

        assertFalse(aceptado);
        assertFalse(sistema.asientoSeleccionado("F5-A4"));
        assertEquals(0, sistema.cantidadSeleccionada());
    }
}