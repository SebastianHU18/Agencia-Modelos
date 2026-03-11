package Interfaz;

import Estructura.Agencia;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private final Agencia agencia;
    private PanelEventos panelEventos;

    public VentanaPrincipal(Agencia agencia) {
        this.agencia = agencia;

        setTitle("Agencia de Modelos");
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(245, 247, 250));

        add(crearHeader(), BorderLayout.NORTH);
        add(crearTabs(), BorderLayout.CENTER);
        add(crearFooter(), BorderLayout.SOUTH);
    }

    private JPanel crearHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(44, 62, 80));
        panel.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        JLabel titulo = new JLabel("AGENCIA DE MODELOS");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 32));

        JLabel subtitulo = new JLabel("Sistema de gestión de modelos, fotógrafos, lugares y eventos");
        subtitulo.setForeground(new Color(220, 220, 220));
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 6));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(subtitulo);

        panel.add(textos, BorderLayout.WEST);

        return panel;
    }

    private JTabbedPane crearTabs() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 15));
        tabs.setBackground(Color.WHITE);

        PanelModelos panelModelos = new PanelModelos(agencia);
        PanelFotografos panelFotografos = new PanelFotografos(agencia);
        PanelLugares panelLugares = new PanelLugares(agencia);
        panelEventos = new PanelEventos(agencia);

        tabs.addTab("Modelos", panelModelos);
        tabs.addTab("Fotógrafos", panelFotografos);
        tabs.addTab("Lugares", panelLugares);
        tabs.addTab("Eventos", panelEventos);

        tabs.addChangeListener(e -> {
            Component seleccionada = tabs.getSelectedComponent();
            if (seleccionada == panelEventos) {
                panelEventos.refrescarLugares();
            }
        });

        return tabs;
    }

    private JPanel crearFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        panel.setBackground(new Color(245, 247, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 10, 12, 10));

        JButton btnGuardar = new JButton("Guardar todos los datos");
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGuardar.setPreferredSize(new Dimension(220, 42));

        JButton btnCargar = new JButton("Cargar datos");
        btnCargar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCargar.setPreferredSize(new Dimension(180, 42));

        btnGuardar.addActionListener(e -> {
            agencia.guardarTodo();
            JOptionPane.showMessageDialog(
                    this,
                    "Datos guardados correctamente.",
                    "Guardado exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        btnCargar.addActionListener(e -> {
            Agencia nuevaAgencia = new Agencia();
            nuevaAgencia.cargarTodo();

            VentanaPrincipal nuevaVentana = new VentanaPrincipal(nuevaAgencia);
            nuevaVentana.setVisible(true);

            dispose();

            JOptionPane.showMessageDialog(
                    nuevaVentana,
                    "Datos cargados correctamente.",
                    "Carga exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        panel.add(btnGuardar);
        panel.add(btnCargar);

        return panel;
    }
}