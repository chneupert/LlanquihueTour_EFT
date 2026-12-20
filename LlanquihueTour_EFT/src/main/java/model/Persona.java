package model;

import java.util.Objects;
import util.Validaciones;

/** Clase base de personas vinculadas a la agencia. */
public class Persona implements Registrable {
    @Override
    public String mostrarResumen() { return toString(); }
    private String rut;
    private String nombre;
    private String telefono;
    private Direccion direccion;

    public Persona(String rut, String nombre, String telefono, Direccion direccion) {
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = Validaciones.rut(rut); }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = Validaciones.texto(nombre, "nombre"); }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = Validaciones.texto(telefono, "telefono"); }
    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) { this.direccion = validarDireccion(direccion); }

    private Direccion validarDireccion(Direccion direccion) {
        if (direccion == null) throw new exception.DatoInvalidoException("Dirección obligatoria");
        return direccion;
    }

    @Override
    public String toString() {
        return "RUT: " + rut + ", nombre: " + nombre + ", telefono: " + telefono + ", direccion: " + direccion;
    }
}
