package model;

/** Contrato común de las entidades gestionadas. */
public interface Registrable {
    String mostrarResumen();
    default String mostrarDatos() { return mostrarResumen(); }
}
