package model;

import util.Validaciones;

/** Dirección de contacto de una persona (composición). */
public class Direccion {
    private String calle;
    private String numero;
    private String comuna;
    private String region;

    public Direccion(String calle, String numero, String comuna, String region) {
        setCalle(calle);
        setNumero(numero);
        setComuna(comuna);
        setRegion(region);
    }

    public String getCalle() { return calle; }
    public void setCalle(String calle) { this.calle = Validaciones.texto(calle, "calle"); }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = Validaciones.texto(numero, "numero"); }
    public String getComuna() { return comuna; }
    public void setComuna(String comuna) { this.comuna = Validaciones.texto(comuna, "comuna"); }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = Validaciones.texto(region, "region"); }

    @Override
    public String toString() {
        return calle + " " + numero + ", " + comuna + ", " + region;
    }
}
