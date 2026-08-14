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

        // Precondición: confirmar que F5-A4 está ocupado
        assertTrue(sistema.asientoOcupado("F5-A4"), "F5-A4 debe estar ocupado en el mapa");

        boolean aceptado = sistema.seleccionar("F5-A4");

        assertFalse(aceptado, "seleccionar() debe rechazar un asiento ocupado");
        assertFalse(sistema.asientoSeleccionado("F5-A4"), "F5-A4 no debe quedar marcado como seleccionado");
        assertEquals(0, sistema.cantidadSeleccionada(), "La cantidad seleccionada debe permanecer en 0");
    }

    @Test
    // FIX: cubrir el caso de un ID que no existe en el mapa
    void asientoInexistenteNoSePuedeSeleccionar() {
        SeleccionDeAsientos sistema = new SeleccionDeAsientos();

        boolean aceptado = sistema.seleccionar("ZZ-A99");

        assertFalse(aceptado, "seleccionar() debe retornar false para un ID que no existe");
        assertEquals(0, sistema.cantidadSeleccionada(), "La cantidad no debe cambiar");
    }
}
