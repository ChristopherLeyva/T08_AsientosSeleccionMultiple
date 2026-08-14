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

        // FIX: verificar que deseleccionar() confirma la operación con true
        boolean resultado = sistema.deseleccionar("F5-A1");
        assertTrue(resultado, "deseleccionar() debe retornar true cuando el asiento existe");

        assertFalse(sistema.asientoSeleccionado("F5-A1"), "F5-A1 no debe seguir seleccionado");
        assertTrue(sistema.asientoSeleccionado("F5-A2"),  "F5-A2 debe seguir seleccionado");
        assertEquals(1, sistema.cantidadSeleccionada(), "Solo debe quedar 1 asiento seleccionado");
        assertEquals(50.0, sistema.totalSeleccion(), 0.001, "El total debe ser S/ 50.00");
    }

    @Test
    void deseleccionarAsientoNoExistenteRetornaFalse() {
        SeleccionDeAsientos sistema = new SeleccionDeAsientos();

        // FIX: cubrir el caso de ID inválido
        boolean resultado = sistema.deseleccionar("ZZ-A99");
        assertFalse(resultado, "deseleccionar() debe retornar false si el asiento no existe");
        assertEquals(0, sistema.cantidadSeleccionada(), "La cantidad no debe cambiar");
    }
}
