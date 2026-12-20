package app;
import data.GestorEntidades;
import java.io.IOException;
import java.nio.file.Path;
import javax.swing.SwingUtilities;
import service.CargadorEntidades;
import ui.VentanaPrincipal;
/** Punto de entrada de la Evaluación Final Transversal. */
public class Main {
    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new java.io.PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
        GestorEntidades gestor = new GestorEntidades();
        CargadorEntidades cargador = new CargadorEntidades();
        for (String nombre : new String[]{"personas", "guias", "vehiculos", "colaboradores"}) {
            try { cargador.cargar(Path.of("datos", nombre + ".txt"), gestor); }
            catch (IOException ex) { System.err.println("No se pudo cargar " + nombre + ": " + ex.getMessage()); }
        }
        System.out.println(gestor.mostrarEntidades());
        if (args.length == 0 || !args[0].equals("--consola")) {
            SwingUtilities.invokeLater(() -> new VentanaPrincipal(gestor).setVisible(true));
        }
    }
}
