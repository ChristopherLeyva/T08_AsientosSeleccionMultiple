package com.christopher.testing.model;

/**
 * Representa un asiento del mapa de asientos de un evento.
 */
public class Asiento {

    private final String id;
    private final String fila;
    private final int numero;
    private final double precio;
    private final EstadoAsiento estado;
    private boolean seleccionado;

    public Asiento(String id, String fila, int numero, double precio, EstadoAsiento estado) {
        this.id = id;
        this.fila = fila;
        this.numero = numero;
        this.precio = precio;
        this.estado = estado;
    }

    public String getId() {
        return id;
    }

    public String getFila() {
        return fila;
    }

    public int getNumero() {
        return numero;
    }

    public double getPrecio() {
        return precio;
    }

    public EstadoAsiento getEstado() {
        return estado;
    }

    public boolean estaDisponible() {
        return estado == EstadoAsiento.DISPONIBLE;
    }

    public boolean isSeleccionado() {
        return seleccionado;
    }

    public void setSeleccionado(boolean seleccionado) {
        this.seleccionado = seleccionado;
    }
}