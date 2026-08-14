package com.christopher.testing.service;

import com.christopher.testing.model.Asiento;
import com.christopher.testing.model.EstadoAsiento;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Lógica de la funcionalidad "Selección múltiple de asientos" de EventPass.
 *
 * Simula el comportamiento de la página web/web/index.html para poder
 * probar la funcionalidad sin navegador.
 */
public class SeleccionDeAsientos {

    private static final double PRECIO_ASIENTO = 50.00;
    private static final String MENSAJE_SIN_ASIENTOS = "Debe seleccionar al menos un asiento.";

    private final Map<String, Asiento> asientos = new LinkedHashMap<>();

    public SeleccionDeAsientos() {
        crearMapaAsientos();
    }

    private void crearMapaAsientos() {
        agregarFila("F1", false, false, true, false, false, false);
        agregarFila("F2", false, false, false, true, false, false);
        agregarFila("F3", false, false, false, false, false, false);
        agregarFila("F4", false, true, true, false, false, false);
        agregarFila("F5", false, false, false, true, false, false);
        agregarFila("F6", false, false, false, false, false, true);
        agregarFila("F7", true, false, false, false, false, false);
    }

    private void agregarFila(String fila, boolean... ocupados) {
        for (int i = 0; i < ocupados.length; i++) {
            String id = fila + "-A" + (i + 1);
            EstadoAsiento estado = ocupados[i] ? EstadoAsiento.OCUPADO : EstadoAsiento.DISPONIBLE;
            asientos.put(id, new Asiento(id, fila, i + 1, PRECIO_ASIENTO, estado));
        }
    }

    /**
     * Selecciona o deselecciona un asiento. Retorna true si la acción se realizó.
     */
    public boolean seleccionar(String idAsiento) {
        Asiento asiento = asientos.get(idAsiento);
        // FALLA 1: no se valida si el asiento está ocupado; se permite seleccionarlo.
        if (asiento == null) {
            return false;
        }
        asiento.setSeleccionado(!asiento.isSeleccionado());
        return true;
    }

    public boolean deseleccionar(String idAsiento) {
        Asiento asiento = asientos.get(idAsiento);
        if (asiento == null) {
            return false;
        }
        // FALLA 2: no se deselecciona realmente el asiento.
        return true;
    }

    public boolean asientoSeleccionado(String idAsiento) {
        Asiento asiento = asientos.get(idAsiento);
        return asiento != null && asiento.isSeleccionado();
    }

    public boolean asientoOcupado(String idAsiento) {
        Asiento asiento = asientos.get(idAsiento);
        return asiento != null && !asiento.estaDisponible();
    }

    public int cantidadSeleccionada() {
        int total = 0;
        for (Asiento a : asientos.values()) {
            if (a.isSeleccionado()) {
                total++;
            }
        }
        return total;
    }

    public double totalSeleccion() {
        return cantidadSeleccionada() * PRECIO_ASIENTO;
    }

    /**
     * Intenta confirmar la reserva. Retorna el mensaje del resultado:
     * un error si no hay asientos seleccionados, o un texto de éxito.
     */
    public String confirmarReserva() {
        // FALLA 3: se confirma la reserva aunque no haya asientos seleccionados.
        return "Reserva confirmada para " + cantidadSeleccionada() + " asiento(s). Total: S/ " + totalSeleccion();
    }
}