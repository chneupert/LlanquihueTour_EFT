package model;

import util.Validaciones;

public class GuiaTuristico extends Persona implements Registrable {
    private String idioma;

    public GuiaTuristico(String rut, String nombre, String telefono, Direccion direccion, String idioma) {
        super(rut, nombre, telefono, direccion);
        setIdioma(idioma);
    }

    public String getIdioma() { return idioma; }

    public void setIdioma(String valor) { this.idioma = Validaciones.texto(valor, "idioma"); }

    @Override
    public String toString() {
        return "Guía turístico: " + super.toString() + ", idioma: " + idioma;
    }
}
