package model;
/** Cliente de la agencia, especializado a partir de Persona. */
public class Cliente extends Persona {
    public Cliente(String rut, String nombre, String telefono, Direccion direccion) {
        super(rut, nombre, telefono, direccion);
    }
    @Override public String toString() { return "Cliente: " + super.toString(); }
}
