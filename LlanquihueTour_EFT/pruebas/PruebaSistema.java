import data.GestorEntidades;
import service.CargadorEntidades;
import model.*;
import java.nio.file.Path;
import exception.DatoInvalidoException;
public class PruebaSistema {
    public static void main(String[] args) throws Exception {
        GestorEntidades g = new GestorEntidades();
        for (String n : new String[]{"personas", "guias", "vehiculos", "colaboradores"})
            new CargadorEntidades().cargar(Path.of("datos", n+".txt"), g);
        if (g.listar().size()!=7 || g.buscarPorRut("12.345.678-5")==null || g.filtrarPorNombre("Ana").size()!=1) throw new AssertionError("Carga o búsqueda");
        g.agregar(new Vehiculo("XYZT25", "Sprinter", 16));
        if (!g.mostrarEntidades().contains("Plazas: 28")) throw new AssertionError("Plazas");
        rechazar(() -> g.agregar(new Vehiculo("XYZT25", "Sprinter", 16)));
        rechazar(() -> util.Validaciones.rut("12.345.678-9"));
        rechazar(() -> new Vehiculo("TEST12", "Bus", 0));
        System.out.println("PRUEBAS OK");
    }
    private static void rechazar(Runnable accion) {
        try { accion.run(); } catch (DatoInvalidoException ex) { return; }
        throw new AssertionError("Se esperaba excepción personalizada");
    }
}
