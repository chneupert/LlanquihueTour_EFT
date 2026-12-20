package service;
import data.GestorEntidades;
import java.io.IOException;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import model.*;
/** Convierte registros de texto UTF-8 en objetos del dominio. */
public class CargadorEntidades {
    public int cargar(Path archivo, GestorEntidades gestor) throws IOException {
        int cantidad = 0, numero = 0;
        for (String linea : Files.readAllLines(archivo, StandardCharsets.UTF_8)) {
            numero++;
            if (linea.isBlank() || linea.startsWith("#")) continue;
            try {
                String[] d = linea.split(";", -1);
                Registrable entidad;
                if (d[0].equals("VEHICULO")) {
                    if (d.length != 4) throw new IllegalArgumentException("Se esperan 4 campos");
                    entidad = new Vehiculo(d[1], d[2], Integer.parseInt(d[3]));
                } else {
                    if (d.length != 9) throw new IllegalArgumentException("Se esperan 9 campos");
                    Direccion dir = new Direccion(d[4], d[5], d[6], d[7]);
                    entidad = switch (d[0]) {
                        case "CLIENTE" -> new Cliente(d[1], d[2], d[3], dir);
                        case "GUIA" -> new GuiaTuristico(d[1], d[2], d[3], dir, d[8]);
                        case "COLABORADOR" -> new ColaboradorExterno(d[1], d[2], d[3], dir, d[8]);
                        case "EMPLEADO" -> {
                            String[] detalle = d[8].split("\\|", -1);
                            if (detalle.length != 2) throw new IllegalArgumentException("Formato cargo|sueldo");
                            yield new Empleado(d[1], d[2], d[3], dir, detalle[0], Integer.parseInt(detalle[1]));
                        }
                        default -> throw new IllegalArgumentException("Tipo desconocido: " + d[0]);
                    };
                }
                gestor.agregar(entidad);
                cantidad++;
            } catch (IllegalArgumentException ex) {
                System.err.println(archivo.getFileName() + ", línea " + numero + ": " + ex.getMessage());
            }
        }
        return cantidad;
    }
}
