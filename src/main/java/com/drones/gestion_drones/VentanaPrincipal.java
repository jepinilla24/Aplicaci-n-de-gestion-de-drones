package com.drones.gestion_drones;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private Cliente cliente;
    private Piloto piloto;
    private DronCarga dron;
    private Mision mision;

    private JTextArea pantalla;

    public VentanaPrincipal() {

        setTitle("Sistema de Gestión de Drones");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));

        JLabel titulo = new JLabel(
                "SISTEMA DE GESTIÓN DE DRONES",
                SwingConstants.CENTER
        );
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        pantalla = new JTextArea();
        pantalla.setEditable(false);
        pantalla.setFont(new Font("Arial", Font.PLAIN, 15));

        panelPrincipal.add(
                new JScrollPane(pantalla),
                BorderLayout.CENTER
        );

        JPanel botones = new JPanel(new GridLayout(2, 4, 10, 10));

        JButton btnCliente = new JButton("Registrar Cliente");
        JButton btnPiloto = new JButton("Registrar Piloto");
        JButton btnDron = new JButton("Registrar Dron");
        JButton btnMision = new JButton("Crear Misión");

        JButton btnIniciar = new JButton("Iniciar Misión");
        JButton btnFinalizar = new JButton("Finalizar Misión");
        JButton btnMantenimiento = new JButton("Mantenimiento");
        JButton btnMostrar = new JButton("Ver Información");

        botones.add(btnCliente);
        botones.add(btnPiloto);
        botones.add(btnDron);
        botones.add(btnMision);
        botones.add(btnIniciar);
        botones.add(btnFinalizar);
        botones.add(btnMantenimiento);
        botones.add(btnMostrar);

        panelPrincipal.add(botones, BorderLayout.SOUTH);

        add(panelPrincipal);

        // ASIGNACIÓN DE EVENTOS
        btnCliente.addActionListener(e -> registrarCliente());
        btnPiloto.addActionListener(e -> registrarPiloto());
        btnDron.addActionListener(e -> registrarDron());
        btnMision.addActionListener(e -> crearMision());

        // INICIAR MISIÓN
        btnIniciar.addActionListener(e -> {
            if (mision == null) {
                mensaje("Primero debes crear una misión.");
                return;
            }
            if (piloto != null && !piloto.operarDron()) {
                mensaje("El piloto no cumple con el mínimo de 10 horas de vuelo.");
                return;
            }
            if (dron != null && !dron.isEstado()) {
                mensaje("El dron no está disponible (en mantenimiento).");
                return;
            }
            mision.iniciar();
            mostrar(">>> LA MISIÓN HA INICIADO EXITOSAMENTE <<<\n\n" + mision.mostrarInfo());
        });

        // FINALIZAR MISIÓN
        btnFinalizar.addActionListener(e -> {
            if (mision == null) {
                mensaje("No existe una misión activa.");
                return;
            }
            mision.finalizar();
            mostrar(">>> LA MISIÓN HA FINALIZADO CORRECTAMENTE <<<");
        });

        // MANTENIMIENTO
        btnMantenimiento.addActionListener(e -> {
            if (dron == null) {
                mensaje("Primero debes registrar un dron.");
                return;
            }
            dron.realizarMantenimiento();
            mostrar("Mantenimiento realizado exitosamente al dron: " + dron.getModelo());
        });

        // VER INFORMACIÓN
        btnMostrar.addActionListener(e -> mostrarInformacion());
    }

    private void registrarCliente() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre del cliente:");
        if (nombre == null || nombre.isBlank()) return;

        String documento = JOptionPane.showInputDialog(this, "Documento:");
        if (documento == null || documento.isBlank()) return;

        String telefono = JOptionPane.showInputDialog(this, "Teléfono:");
        if (telefono == null || telefono.isBlank()) return;

        String correo = JOptionPane.showInputDialog(this, "Correo:");
        if (correo == null || correo.isBlank()) return;

        cliente = new Cliente(1, nombre, documento, telefono, correo);
        mostrar("Cliente registrado correctamente.");
    }

    private void registrarPiloto() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre del piloto:");
        if (nombre == null || nombre.isBlank()) return;

        String documento = JOptionPane.showInputDialog(this, "Documento:");
        if (documento == null || documento.isBlank()) return;

        String telefono = JOptionPane.showInputDialog(this, "Teléfono:");
        if (telefono == null || telefono.isBlank()) return;

        String licencia = JOptionPane.showInputDialog(this, "Número de licencia:");
        if (licencia == null || licencia.isBlank()) return;

        String horasTexto = JOptionPane.showInputDialog(this, "Horas de vuelo:");
        if (horasTexto == null || horasTexto.isBlank()) return;

        try {
            double horas = Double.parseDouble(horasTexto);
            piloto = new Piloto(1, nombre, documento, telefono, licencia, horas);
            mostrar("Piloto registrado correctamente.");
        } catch (NumberFormatException ex) {
            mensaje("Las horas de vuelo deben ser un valor numérico válido.");
        }
    }

    private void registrarDron() {
        String modelo = JOptionPane.showInputDialog(this, "Modelo del dron:");
        if (modelo == null || modelo.isBlank()) return;

        String autonomiaTexto = JOptionPane.showInputDialog(this, "Autonomía en horas:");
        if (autonomiaTexto == null || autonomiaTexto.isBlank()) return;

        String capacidadTexto = JOptionPane.showInputDialog(this, "Capacidad de carga en kg:");
        if (capacidadTexto == null || capacidadTexto.isBlank()) return;

        try {
            double autonomia = Double.parseDouble(autonomiaTexto);
            double capacidad = Double.parseDouble(capacidadTexto);

            dron = new DronCarga(1, modelo, autonomia, capacidad);
            mostrar("Dron registrado correctamente.");
        } catch (NumberFormatException ex) {
            mensaje("La autonomía y la capacidad deben ser valores numéricos válidos.");
        }
    }

    private void crearMision() {
        if (cliente == null || piloto == null || dron == null) {
            mensaje("Debes registrar primero un cliente, un piloto y un dron.");
            return;
        }

        String destino = JOptionPane.showInputDialog(this, "Destino de la misión:");
        if (destino == null || destino.isBlank()) return;

        String fecha = JOptionPane.showInputDialog(this, "Fecha:");
        if (fecha == null || fecha.isBlank()) return;

        String duracionTexto = JOptionPane.showInputDialog(this, "Duración en horas:");
        if (duracionTexto == null || duracionTexto.isBlank()) return;

        try {
            double duracion = Double.parseDouble(duracionTexto);

            mision = new Mision(1, destino, fecha, duracion);
            mision.asignarCliente(cliente);
            mision.asignarPiloto(piloto);
            mision.asignarDron(dron);

            mostrar("Misión creada y asignada correctamente.");
        } catch (NumberFormatException ex) {
            mensaje("La duración debe ser un valor numérico válido.");
        }
    }

    private void mostrarInformacion() {
        StringBuilder informacion = new StringBuilder();

        if (cliente != null) {
            informacion.append("=== CLIENTE ===\n")
                       .append("Nombre: ").append(cliente.getNombre()).append("\n")
                       .append("Documento: ").append(cliente.getDocumento()).append("\n")
                       .append("Teléfono: ").append(cliente.getTelefono()).append("\n")
                       .append("Correo: ").append(cliente.getCorreo()).append("\n\n");
        }

        if (piloto != null) {
            informacion.append("=== PILOTO ===\n")
                       .append("Nombre: ").append(piloto.getNombre()).append("\n")
                       .append("Licencia: ").append(piloto.getLicencia()).append("\n")
                       .append("Horas de vuelo: ").append(piloto.getHorasVuelo()).append("\n")
                       .append("Apto para volar: ").append(piloto.operarDron() ? "Sí" : "No (requiere 10 hrs)").append("\n\n");
        }

        if (dron != null) {
            informacion.append("=== DRON ===\n")
                       .append(dron.toString()).append("\n")
                       .append("Estado: ").append(dron.isEstado() ? "Operativo" : "En mantenimiento").append("\n\n");
        }

        if (mision != null) {
            informacion.append("=== MISIÓN ===\n")
                       .append(mision.mostrarInfo());
        }

        if (informacion.length() == 0) {
            pantalla.setText("No hay información registrada.");
        } else {
            pantalla.setText(informacion.toString());
        }
    }

    private void mostrar(String texto) {
        pantalla.setText(texto);
    }

    private void mensaje(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Atención", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}