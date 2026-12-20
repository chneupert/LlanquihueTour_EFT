package model;

import util.Validaciones;

public class ColaboradorExterno extends Persona implements Registrable {
    private String servicio;

    public ColaboradorExterno(String rut, String nombre, String telefono, Direccion direccion, String servicio) {
        super(rut, nombre, telefono, direccion);
        setServicio(servicio);
    }

    public String getServicio() { return servicio; }

    public void setServicio(String valor) { this.servicio = Validaciones.texto(valor, "servicio"); }

    @Override
    public String toString() {
        return "Colaborador externo: " + super.toString() + ", servicio: " + servicio;
    }
}
