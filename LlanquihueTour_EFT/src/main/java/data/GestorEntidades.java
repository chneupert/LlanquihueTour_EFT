package data;

import java.util.ArrayList;
import java.util.List;
import model.*;

/** Colección polimórfica y operaciones específicas según el tipo. */
public class GestorEntidades {
    private final ArrayList<Registrable> entidades = new ArrayList<>();

    public void agregar(Registrable entidad) {
        if (entidad == null) throw new exception.DatoInvalidoException("Entidad obligatoria");
        for (Registrable existente : entidades) {
            if (entidad instanceof Persona p && existente instanceof Persona e
                    && p.getRut().equalsIgnoreCase(e.getRut())) {
                throw new exception.DatoInvalidoException("RUT duplicado");
            }
            if (entidad instanceof Vehiculo v && existente instanceof Vehiculo e
                    && v.getPatente().equalsIgnoreCase(e.getPatente())) {
                throw new exception.DatoInvalidoException("Patente duplicada");
            }
        }
        entidades.add(entidad);
    }

    /** Busca una persona por RUT normalizado. */
    public Persona buscarPorRut(String rut) {
        String clave = util.Validaciones.rut(rut);
        for (Registrable entidad : entidades) {
            if (entidad instanceof Persona persona && persona.getRut().equals(clave)) return persona;
        }
        return null;
    }

    public List<Registrable> filtrarPorNombre(String nombre) {
        String clave = util.Validaciones.texto(nombre, "nombre").toLowerCase(java.util.Locale.ROOT);
        List<Registrable> resultado = new ArrayList<>();
        for (Registrable entidad : entidades) {
            if (entidad instanceof Persona persona && persona.getNombre().toLowerCase(java.util.Locale.ROOT).contains(clave)) resultado.add(persona);
        }
        return resultado;
    }

    public String mostrarEntidades(List<Registrable> registros) {
        StringBuilder salida = new StringBuilder();
        for (Registrable entidad : registros) salida.append(entidad.mostrarDatos()).append("\n");
        return salida.append("Coincidencias: ").append(registros.size()).toString();
    }

    public List<Registrable> listar() { return List.copyOf(entidades); }

    public String mostrarEntidades() {
        StringBuilder texto = new StringBuilder();
        int plazas = 0, guias = 0, colaboradores = 0;
        for (Registrable entidad : entidades) {
            texto.append(entidad.mostrarResumen()).append("\n");
            if (entidad instanceof GuiaTuristico guia) {
                guias++;
                texto.append("  Atención en idioma: ").append(guia.getIdioma());
            } else if (entidad instanceof Vehiculo vehiculo) {
                plazas += vehiculo.getCapacidad();
                texto.append("  Plazas de transporte: ").append(vehiculo.getCapacidad());
            } else if (entidad instanceof ColaboradorExterno colaborador) {
                colaboradores++;
                texto.append("  Servicio a coordinar: ").append(colaborador.getServicio());
            }
            texto.append("\n");
        }
        return texto.append("Total: ").append(entidades.size())
                .append(" | Guías: ").append(guias).append(" | Plazas: ").append(plazas)
                .append(" | Colaboradores: ").append(colaboradores).toString();
    }
}
