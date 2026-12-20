package ui;

import data.GestorEntidades;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import model.*;

/** Ventana de registro y consulta de entidades. */
public class VentanaPrincipal extends JFrame {
    private final GestorEntidades gestor;
    private final JTextArea salida = new JTextArea(18, 75);

    public VentanaPrincipal(GestorEntidades gestor) {
        super("Llanquihue Tour - Evaluación Final Transversal");
        this.gestor = gestor;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel botones = new JPanel(new GridLayout(2, 4, 6, 6));
        for (String tipo : new String[]{"Cliente", "Empleado", "Guía turístico", "Vehículo", "Colaborador externo"}) {
            JButton boton = new JButton("Registrar " + tipo);
            boton.addActionListener(e -> registrar(tipo));
            botones.add(boton);
        }
        JButton actualizar = new JButton("Mostrar registros");
        actualizar.addActionListener(e -> mostrar());
        botones.add(actualizar);
        JButton buscar = new JButton("Buscar por RUT");
        buscar.addActionListener(e -> consultar(true));
        botones.add(buscar);
        JButton filtrar = new JButton("Filtrar por nombre");
        filtrar.addActionListener(e -> consultar(false));
        botones.add(filtrar);
        salida.setEditable(false);
        salida.setLineWrap(true);
        salida.setWrapStyleWord(true);
        add(botones, BorderLayout.NORTH);
        add(new JScrollPane(salida), BorderLayout.CENTER);
        mostrar();
        pack();
        setLocationRelativeTo(null);
    }

    private void mostrar() { publicar(gestor.mostrarEntidades()); }

    private void publicar(String texto) {
        salida.setText(texto);
        salida.setCaretPosition(0);
        System.out.println(texto);
    }

    private void consultar(boolean porRut) {
        String valor = JOptionPane.showInputDialog(this, porRut ? "Ingrese RUT" : "Ingrese nombre o parte del nombre");
        if (valor == null) return;
        try {
            if (porRut) {
                Persona persona = gestor.buscarPorRut(valor);
                publicar(persona == null ? "Sin coincidencias" : persona.mostrarDatos());
            } else publicar(gestor.mostrarEntidades(gestor.filtrarPorNombre(valor)));
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrar(String tipo) {
        boolean vehiculo = tipo.equals("Vehículo");
        String[] campos = vehiculo ? new String[]{"Patente", "Modelo", "Capacidad"}
                : new String[]{"RUT", "Nombre", "Teléfono", "Calle", "Número", "Comuna", "Región",
                    tipo.equals("Guía turístico") ? "Idioma" : tipo.equals("Empleado") ? "Cargo" : "Servicio"};
        if (tipo.equals("Cliente")) campos = java.util.Arrays.copyOf(campos, 7);
        if (tipo.equals("Empleado")) { campos = java.util.Arrays.copyOf(campos, 9); campos[8] = "Sueldo"; }
        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        JTextField[] entradas = new JTextField[campos.length];
        for (int i = 0; i < campos.length; i++) {
            formulario.add(new JLabel(campos[i]));
            entradas[i] = new JTextField(18);
            formulario.add(entradas[i]);
        }
        while (JOptionPane.showConfirmDialog(this, formulario, "Registrar " + tipo,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            try {
                String[] d = new String[entradas.length];
                for (int i = 0; i < d.length; i++) d[i] = entradas[i].getText();
                Registrable entidad;
                if (vehiculo) {
                    entidad = new Vehiculo(d[0], d[1], Integer.parseInt(d[2].trim()));
                } else {
                    Direccion direccion = new Direccion(d[3], d[4], d[5], d[6]);
                    entidad = switch (tipo) {
                        case "Cliente" -> new Cliente(d[0], d[1], d[2], direccion);
                        case "Empleado" -> new Empleado(d[0], d[1], d[2], direccion, d[7], Integer.parseInt(d[8].trim()));
                        case "Guía turístico" -> new GuiaTuristico(d[0], d[1], d[2], direccion, d[7]);
                        default -> new ColaboradorExterno(d[0], d[1], d[2], direccion, d[7]);
                    };
                }
                gestor.agregar(entidad);
                mostrar();
                return;
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un número entero válido.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
