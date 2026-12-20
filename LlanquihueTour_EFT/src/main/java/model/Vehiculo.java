package model;

import util.Validaciones;

public class Vehiculo implements Registrable {
    private final String patente;
    private String modelo;
    private int capacidad;

    public Vehiculo(String patente, String modelo, int capacidad) {
        this.patente = Validaciones.texto(patente, "patente").toUpperCase(java.util.Locale.ROOT);
        setModelo(modelo);
        setCapacidad(capacidad);
    }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = Validaciones.texto(modelo, "modelo"); }
    public void setCapacidad(int capacidad) {
        if (capacidad <= 0) {
            throw new exception.DatoInvalidoException("La capacidad debe ser positiva");
        }
        this.capacidad = capacidad;
    }

    public String getPatente() { return patente; }
    public int getCapacidad() { return capacidad; }

    @Override
    public String mostrarResumen() { return toString(); }

    @Override
    public String toString() {
        return "Vehículo: " + patente + ", modelo: " + modelo + ", capacidad: " + capacidad;
    }
}
