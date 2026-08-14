package com.christopher.testing;

import com.christopher.testing.service.SeleccionDeAsientos;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * CP-04 – Confirmar reserva sin ningún asiento seleccionado.
 * Resultado esperado: el sistema bloquea la reserva y muestra un mensaje de validación.
 */
class CP04ConfirmarSinAsientosTest {

    @Test
    void confirmarSinAsientosMuestraMensajeDeValidacion() {
        SeleccionDeAsientos sistema = new SeleccionDeAsientos();

        String resultado = sistema.confirmarReserva();

        assertEquals(0, sistema.cantidadSeleccionada());
        assertTrue(resultado.contains("al menos un asiento"));
    }

    @Test
    void confirmarConAsientosConfirmaReserva() {
        SeleccionDeAsientos sistema = new SeleccionDeAsientos();
        sistema.seleccionar("F1-A1");
        sistema.seleccionar("F1-A2");

        String resultado = sistema.confirmarReserva();

        assertTrue(resultado.contains("Reserva confirmada"));
        assertTrue(resultado.contains("2 asiento"));
    }
}