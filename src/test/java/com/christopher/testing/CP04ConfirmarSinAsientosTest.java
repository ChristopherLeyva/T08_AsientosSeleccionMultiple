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

        // FIX: verificar la precondición ANTES de llamar a confirmarReserva(),
        // no después. Así queda claro que es una condición de entrada, no de salida.
        assertEquals(0, sistema.cantidadSeleccionada(), "Precondición: no debe haber asientos seleccionados");

        String resultado = sistema.confirmarReserva();

        assertTrue(resultado.contains("al menos un asiento"),
                "El mensaje debe indicar que se necesita al menos un asiento");
    }

    @Test
    void confirmarConAsientosConfirmaReserva() {
        SeleccionDeAsientos sistema = new SeleccionDeAsientos();
        sistema.seleccionar("F1-A1");
        sistema.seleccionar("F1-A2");

        // Precondición: confirmar que los asientos quedaron seleccionados
        assertEquals(2, sistema.cantidadSeleccionada(), "Precondición: deben estar 2 asientos seleccionados");

        String resultado = sistema.confirmarReserva();

        assertTrue(resultado.contains("Reserva confirmada"),
                "El mensaje debe confirmar la reserva");
        assertTrue(resultado.contains("2 asiento"),
                "El mensaje debe indicar la cantidad de asientos");
    }
}
